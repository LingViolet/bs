package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.CuowufankuiDao;
import com.uie.entity.CuowufankuiEntity;
import com.uie.service.CuowufankuiService;
import com.uie.entity.view.CuowufankuiView;

@Service("cuowufankuiService")
public class CuowufankuiServiceImpl extends ServiceImpl<CuowufankuiDao, CuowufankuiEntity> implements CuowufankuiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CuowufankuiEntity> page = baseMapper.selectPage(new Query<CuowufankuiEntity>(params).getPage(),new QueryWrapper<CuowufankuiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CuowufankuiEntity> wrapper) {
        Page<CuowufankuiEntity> page = baseMapper.selectPage(new Query<CuowufankuiEntity>(params).getPage(),wrapper);
        Page<CuowufankuiView> pageVo = (Page<CuowufankuiView>)page.convert(CuowufankuiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CuowufankuiView> selectListView(QueryWrapper<CuowufankuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CuowufankuiView selectView(QueryWrapper<CuowufankuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
