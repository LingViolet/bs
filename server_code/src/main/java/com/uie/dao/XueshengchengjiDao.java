package com.uie.dao;

import com.uie.entity.XueshengchengjiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengchengjiView;


/**
 * 学生成绩
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XueshengchengjiDao extends BaseMapper<XueshengchengjiEntity> {
	
	List<XueshengchengjiView> selectListView(@Param("ew") QueryWrapper<XueshengchengjiEntity> wrapper);

	List<XueshengchengjiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<XueshengchengjiEntity> wrapper);
	
	XueshengchengjiView selectView(@Param("ew") QueryWrapper<XueshengchengjiEntity> wrapper);


}
