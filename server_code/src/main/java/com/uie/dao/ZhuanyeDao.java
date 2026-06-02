package com.uie.dao;

import com.uie.entity.ZhuanyeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.ZhuanyeView;


/**
 * 专业
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
public interface ZhuanyeDao extends BaseMapper<ZhuanyeEntity> {
	
	List<ZhuanyeView> selectListView(@Param("ew") QueryWrapper<ZhuanyeEntity> wrapper);

	List<ZhuanyeView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ZhuanyeEntity> wrapper);
	
	ZhuanyeView selectView(@Param("ew") QueryWrapper<ZhuanyeEntity> wrapper);


}
