package com.uie.dao;

import com.uie.entity.JingsaixiangmuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.JingsaixiangmuView;


/**
 * 竞赛项目
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface JingsaixiangmuDao extends BaseMapper<JingsaixiangmuEntity> {
	
	List<JingsaixiangmuView> selectListView(@Param("ew") QueryWrapper<JingsaixiangmuEntity> wrapper);

	List<JingsaixiangmuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<JingsaixiangmuEntity> wrapper);
	
	JingsaixiangmuView selectView(@Param("ew") QueryWrapper<JingsaixiangmuEntity> wrapper);


}
