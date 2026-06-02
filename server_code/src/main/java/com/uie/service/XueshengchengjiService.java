package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.XueshengchengjiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengchengjiView;


/**
 * 学生成绩
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XueshengchengjiService extends IService<XueshengchengjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XueshengchengjiView> selectListView(QueryWrapper<XueshengchengjiEntity> wrapper);
   	
   	XueshengchengjiView selectView(@Param("ew") QueryWrapper<XueshengchengjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XueshengchengjiEntity> wrapper);
   	

}

