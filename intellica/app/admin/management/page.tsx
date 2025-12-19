import React from 'react';
import Management from "@/app/admin/management/Dummy";
import {AdminSectionCards} from "@/components/admin/dashboard/sections-card";
import {AdminDataTable, adminDataTableSchema} from "@/components/admin/dashboard/admin-data-table";
import data from "./data.json"

const Page = () => {
    return (
            <>
                <AdminSectionCards/>
                <AdminDataTable data={data}/>
            </>

    );
};

export default Page;