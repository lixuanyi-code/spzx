import request from '@/utils/request'

const base_api = '/admin/system/sysUser'

// 分页查询用户数据
export const GetSysUserListByPage = (pageNum, pageSize, sysUserDto) => {
    return request({
        url: `${base_api}/findByPage/${pageNum}/${pageSize}`,
        method: 'get',
        params: sysUserDto,
    })
}

// 用户添加
export const SaveSysUser = (sysUser) => {
    return request({
        url: `${base_api}/saveSysUser`,
        method: 'post',
        data: sysUser,
    })
}

// 用户修改
export const UpdateSysUser = (sysUser) => {
    return request({
        url: `${base_api}/updateSysUser`,
        method: 'put',
        data: sysUser,
    })
}

// 用户删除
export const DeleteSysUser = (userId) => {
    return request({
        url: `${base_api}/deleteById/${userId}`,
        method: 'delete',
    })
}

// 给用户分配角色请求
export const DoAssignRoleToUser = (assginRoleVo) => {
    return request({
        url: "/admin/system/sysUser/doAssign",
        method: 'post',
        data: assginRoleVo
    })
}
