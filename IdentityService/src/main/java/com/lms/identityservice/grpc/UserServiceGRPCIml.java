package com.lms.identityservice.grpc;

import com.LMS.DTOs.RolesDTO.RoleResponseDTO;
import com.LMS.DTOs.UserService.UserResponseDTO;
import com.LMS.Exceptions.InvalidCredentialsException;
import com.lms.identityservice.Service.Tenant.UserService;
import com.lms.tenantcore.TenantContext;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class UserServiceGRPCIml extends UserServiceGrpc.UserServiceImplBase {

    private final UserService userService;

    @Override
    public void authenticateUser(LoginRequestDTO request, StreamObserver<UserResponseGrpc> responseObserver) {
        TenantContext.setCurrentTenant(request.getSchemaName());
        try {
            UserResponseDTO responseDTO = userService.authenticateUser(request.getEmail(), request.getPassword());

            List<String> roleNames = responseDTO.roles().stream()
                    .map(RoleResponseDTO::roleName)
                    .toList();

            UserResponseGrpc responseGrpc = UserResponseGrpc.newBuilder()
                    .setUserId(responseDTO.userId().toString())
                    .setFirstName(responseDTO.firstName())
                    .setLastName(responseDTO.lastName())
                    .setEmail(responseDTO.email())
                    .setPhoneNumber(responseDTO.phoneNumber())
                    .setAccountStatus(responseDTO.accountStatus().toString())
                    .addAllRoles(roleNames)
                    .setSuccess(true)
                    .setMessage("Authentication successful")
                    .build();

            responseObserver.onNext(responseGrpc);
            responseObserver.onCompleted();

        } catch (InvalidCredentialsException exception) {
            // Better error handling
            responseObserver.onError(io.grpc.Status.UNAUTHENTICATED
                    .withDescription(exception.getMessage())
                    .withCause(exception)
                    .asRuntimeException());
        } catch (Exception exception) {
            // Handle other exceptions
            responseObserver.onError(io.grpc.Status.INTERNAL
                    .withDescription("Internal server error")
                    .withCause(exception)
                    .asRuntimeException());
        } finally {
            TenantContext.removeCurrentTenant();
        }
    }

}

