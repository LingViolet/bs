package com.uie.dao;

import com.uie.entity.ConfigEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.ConfigView;


/**
 * 轮播图
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface ConfigDao extends BaseMapper<ConfigEntity> {
	
	List<ConfigView> selectListView(@Param("ew") QueryWrapper<ConfigEntity> wrapper);

	List<ConfigView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ConfigEntity> wrapper);
	
	ConfigView selectView(@Param("ew") QueryWrapper<ConfigEntity> wrapper);


}
