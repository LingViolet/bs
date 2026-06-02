package com.uie.dao;

import com.uie.entity.BaomingxiangmuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.BaomingxiangmuView;


/**
 * 报名项目
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface BaomingxiangmuDao extends BaseMapper<BaomingxiangmuEntity> {
	
	List<BaomingxiangmuView> selectListView(@Param("ew") QueryWrapper<BaomingxiangmuEntity> wrapper);

	List<BaomingxiangmuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<BaomingxiangmuEntity> wrapper);
	
	BaomingxiangmuView selectView(@Param("ew") QueryWrapper<BaomingxiangmuEntity> wrapper);


}
