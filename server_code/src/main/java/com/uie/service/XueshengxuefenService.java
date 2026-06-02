package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.XueshengxuefenEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengxuefenView;


/**
 * 学生学分
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
public interface XueshengxuefenService extends IService<XueshengxuefenEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XueshengxuefenView> selectListView(QueryWrapper<XueshengxuefenEntity> wrapper);
   	
   	XueshengxuefenView selectView(@Param("ew") QueryWrapper<XueshengxuefenEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XueshengxuefenEntity> wrapper);
   	

}

