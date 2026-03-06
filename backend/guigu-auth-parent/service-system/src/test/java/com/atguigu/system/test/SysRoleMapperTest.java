package com.atguigu.system.test;

import com.atguigu.model.system.SysRole;
import com.atguigu.system.mapper.SysRoleMapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class SysRoleMapperTest {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Test
    public void findAll() {
        List<SysRole> list = sysRoleMapper.selectList(null);
        for (SysRole sysRole : list) {
            System.out.println(sysRole);
        }
    }

    @Test
    public void add() {
        SysRole sysRole = new SysRole();
        sysRole.setRoleName("test role");
        sysRole.setRoleCode("test manager");
        sysRole.setDescription("test description");
        int rows = sysRoleMapper.insert(sysRole);
        System.out.println(rows);
    }

    @Test
    public void update() {
        SysRole sysRole = sysRoleMapper.selectById(1);
        sysRole.setDescription("administrator");
        sysRoleMapper.updateById(sysRole);
    }

    @Test
    public void deleteId() {
        int rows = sysRoleMapper.deleteById(2);
    }

    @Test
    public void testBaseDelete() {
        int i = sysRoleMapper.deleteBatchIds(Arrays.asList(1, 2));
    }

    @Test
    public void testSelect() {
        QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
        wrapper.like("role_name", "管理员");
        List<SysRole> list = sysRoleMapper.selectList(wrapper);
        System.out.println(list);

    }

    @Test
    public void testDelete() {
        QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
        wrapper.eq("role_name", "用户管理员");
        sysRoleMapper.delete(wrapper);
    }
}
