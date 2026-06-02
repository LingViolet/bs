<template>
	<div>
		<div class="home_box">
			<!-- 协同过滤赛事推荐 -->
			<div class="recommend_view" v-if="jingsaixiangmuRecommendList.length">
				<div class="recommend_header">
					<div>
						<div class="recommend_title">为你推荐</div>
						<div class="recommend_subtitle">根据你的报名分类偏好和相似学生报名记录生成</div>
					</div>
					<div class="recommend_more" @click="moreClick('jingsaixiangmu')">查看更多 +</div>
				</div>
				<div class="recommend_list">
					<div class="recommend_item" v-for="(item,index) in jingsaixiangmuRecommendList" :key="index" @click="detailClick('jingsaixiangmu',item.id)">
						<div class="recommend_img">
							<img v-if="isHttp(item.jingsaitupian)" :src="item.jingsaitupian.split(',')[0]" alt="">
							<img v-else :src="item.jingsaitupian?$config.url + item.jingsaitupian.split(',')[0]:''" alt="">
						</div>
						<div class="recommend_content">
							<div class="recommend_name">{{item.jingsaimingcheng}}</div>
							<div class="recommend_meta">{{item.xiangmufenlei}} · {{item.jingsaidengji}}</div>
							<div class="recommend_time">赛事时间：{{item.jingsaishijian}}</div>
						</div>
					</div>
				</div>
			</div>
			<!-- 电竞赛事首页展示 -->
			<div class="homeList_view">
				<div class="homeList_title">
                    <span>电竞赛事展示</span>
                </div>
				<div class="categoryList">
					<div class="item" @click="jingsaixiangmuCategoryChange(-1)" style="cursor: pointer" :class="{active:jingsaixiangmu_index==-1}">全部</div>
					<div class="item" v-for="(item,index) in jingsaixiangmuCategorys" @click="jingsaixiangmuCategoryChange(index)" :class="{active:jingsaixiangmu_index==index}" style="cursor: pointer">
						{{item}}
					</div>
				</div>
				<div class="homeList">
					<div class="item" v-for="(item,index) in jingsaixiangmuHomeList" :key="index" @click="detailClick('jingsaixiangmu',item.id)">
						<div class="img-box">
							<img v-if="isHttp(item.jingsaitupian)" :src="item.jingsaitupian.split(',')[0]" alt="">
							<img v-else :src="item.jingsaitupian?$config.url + item.jingsaitupian.split(',')[0]:''" alt="">
						</div>
						<div class="content-box">
							<div class="title">
								{{item.jingsaimingcheng}}
							</div>
							<div class="title">
								赛事级别：{{item.jingsaidengji}}
							</div>
						</div>
					</div>
				</div>
				<div class="homeList_more_view" @click="moreClick('jingsaixiangmu')">
					<span class="homeList_more_text">查看更多 +</span>
				</div>
			</div>
			<div class="appendBox1"></div>
		</div>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//电竞赛事首页展示
	const jingsaixiangmuCategorys = ref([])
	const jingsaixiangmu_index = ref(-1)
	const getjingsaixiangmuCategorys = () => {
		context?.$http({
			url: 'option/xiangmufenlei/xiangmufenlei',
			method: 'get'
		}).then(res => {
			jingsaixiangmuCategorys.value = res.data.data
		})
	}
	getjingsaixiangmuCategorys()
	const jingsaixiangmuCategoryChange = (index)=>{
		jingsaixiangmu_index.value = index
		getjingsaixiangmuHomeList()
	}
	const jingsaixiangmuHomeList = ref([])
	const jingsaixiangmuRecommendList = ref([])
	const getjingsaixiangmuRecommendList = () => {
		context?.$http({
			url: 'jingsaixiangmu/recommend',
			method: 'get',
			params: {
				limit: 4
			}
		}).then(res => {
			jingsaixiangmuRecommendList.value = res.data.data || []
		}).catch(() => {
			jingsaixiangmuRecommendList.value = []
		})
	}
	const getjingsaixiangmuHomeList = () => {
		let params = {
			page: 1,
			limit: 4,
            sort:'id',
            order:'desc',
		}
		if(jingsaixiangmu_index.value>=0){
            params.xiangmufenlei = jingsaixiangmuCategorys.value[jingsaixiangmu_index.value]
		}
		context?.$http({
			url: 'jingsaixiangmu/list',
			method: 'get',
			params: params
		}).then(res => {
			jingsaixiangmuHomeList.value = res.data.data.list
			jingsaixiangmuHomeList.value.forEach(item=>{
				if(!isHttp(item.jingsaitupian)){
					item.imgUrls = item.jingsaitupian.split(',').map(item=>context.$config.url+item)
				}
			})
		})
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		getjingsaixiangmuRecommendList()
		//电竞赛事首页展示
		getjingsaixiangmuHomeList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1.05) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.homeList_more_view {
			cursor: pointer;
			.homeList_more_text {
			}
		}
	}
	// 首页展示
</style>
<style lang="scss">
.home_box{
    width: 100%;
    margin: 0px auto;
    padding:0 calc((100% - 1200px)/2);
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
}
.home_box .appendBox1{
    width: 100%;
    height:0px;
    background:#f00;
    order:5;
}
.recommend_view{
    width: 100%;
    margin:20px auto 0;
    padding: 28px 28px 32px;
    border-radius: 14px;
    background: linear-gradient(135deg, rgba(255,255,255,1) 0%, rgba(247,250,255,1) 100%);
    border: 1px solid #e8eef8;
    box-shadow: 0 10px 28px rgba(16, 67, 169, 0.08);
    order: 4;
}
.recommend_header{
    display:flex;
    align-items:flex-start;
    justify-content:space-between;
    margin-bottom:22px;
}
.recommend_title{
    font-size:24px;
    font-weight:700;
    color:#1f2d3d;
    position:relative;
    padding-left:14px;
}
.recommend_title:before{
    content:"";
    position:absolute;
    left:0;
    top:4px;
    width:4px;
    height:24px;
    border-radius:4px;
    background:var(--theme);
}
.recommend_subtitle{
    margin-top:8px;
    color:#7a8494;
    font-size:14px;
}
.recommend_more{
    color:var(--theme);
    cursor:pointer;
    line-height:32px;
}
.recommend_list{
    display:grid;
    grid-template-columns:repeat(4, minmax(0, 1fr));
    gap:18px;
}
.recommend_item{
    background:#fff;
    border:1px solid #edf1f7;
    border-radius:12px;
    overflow:hidden;
    cursor:pointer;
    transition:all .25s ease;
}
.recommend_item:hover{
    transform:translateY(-4px);
    box-shadow:0 12px 26px rgba(16, 67, 169, 0.12);
}
.recommend_img{
    width:100%;
    height:150px;
    overflow:hidden;
    background:#f5f7fb;
}
.recommend_img img{
    width:100%;
    height:100%;
    object-fit:cover;
    transition:transform .25s ease;
}
.recommend_item:hover .recommend_img img{
    transform:scale(1.05);
}
.recommend_content{
    padding:14px;
}
.recommend_name{
    font-size:16px;
    font-weight:600;
    color:#202b3c;
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
.recommend_meta{
    margin-top:8px;
    color:var(--theme);
    font-size:14px;
}
.recommend_time{
    margin-top:8px;
    color:#8a94a6;
    font-size:13px;
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
/* 总盒子 */
.homeList_view{
    width: 100%;
    margin:20px auto;
    padding: 80px 20px 50px;
    border:1px solid #eee;
    background: #fff;
    position:relative;
    order: 6;
    display:flex;
    flex-wrap:wrap;
    justify-content:space-between;
    align-items: flex-start;
    align-content: flex-start;
}

/* 标题 */
.homeList_view .homeList_title {
	position:absolute;
	top:-6px;
	left:calc((100% - 1200px)/2 + 30px);
}
.homeList_view .homeList_title:after {
	position:absolute;
	content:"";
	display:block;
	width:0;
	height:0;
	border-left:48px solid transparent;
	border-right:100px solid transparent;
	border-top:20px solid var(--theme);
}
.homeList_view .homeList_title span {
	position:relative;
	display:inline-block;
	text-align:center;
	background:var(--theme);
	font-size:18px;
	color:#fff;
	line-height:1;
	padding:15px 8px 10px;
	border-top-right-radius:8px;
	min-width:150px;
}
.homeList_view .homeList_title span:before,.homeList_view .homeList_title span:after {
	position:absolute;
	content:"";
	display:block;
}
.homeList_view .homeList_title span:before {
	background:var(--theme);
	height:6px;
	width:6px;
	left:-6px;
	top:0;
}
.homeList_view .homeList_title span:after {
	background:var(--theme2);
	height:6px;
	width:8px;
	border-radius:4px 4px 0 0;
	left:-8px;
	top:0;
}

/* 分类 */
.homeList_view .categoryList{
    width: 100%;
    background: #fff;
    display: flex;
    flex-wrap: wrap;
    margin:20px auto;
    order:0;
    border:0;
}
.homeList_view .categoryList .item{
    background: none;
    line-height:40px;
    color:#333;
    text-align: center;
    margin:0 20px 10px 0;
    cursor:pointer;
    font-size: 15px;
    padding:0 10px;
    border: 1px solid #eee;
    float:left;
}
.homeList_view .categoryList .item:hover{
    color:var(--theme);
    border: 1px solid var(--theme);
}
.homeList_view .categoryList .item.active{
    color:var(--theme);
    border: 1px solid var(--theme);
}

/* 样式七 总盒子 */
.homeList_view .homeList{
    width: calc(100% - 240px);
    margin: 0;
    display: flex;
    flex-wrap: wrap;
    justify-content:flex-start;
    order:2;
    flex:1;
}
.homeList_view .homeList .item{
    width: calc(50% - 20px);
    margin: 0px 20px 20px 0px;
    padding:10px;
    background: none;
    cursor: pointer;
    overflow:hidden;
    position:relative;
    display:flex;
    flex-wrap:wrap;
    justify-content:space-between;
    border:1px solid #ddd;
}
.homeList_view .homeList .item:nth-child(2n){
    margin-right:0px;
} 

.homeList_view .homeList .item .img-box{
    width: 200px;
    height: 168px;
    overflow: hidden;
    margin: 0px;
    text-align:center;
}
.homeList_view .homeList .item .img-box img{
    width: 100%;
    height: 100%;
    object-fit: cover;
}
.homeList_view .homeList .item .content-box{
    width: calc(100% - 220px);
}

.homeList_view .homeList .item .content-box .title{
    width: 100%;
    line-height: 24px;
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
.homeList_view .homeList .item:hover .content-box .title{
    color: #000;
}
.homeList_view .homeList .item .content-box .price{
    width: 100%;
    text-align:left;
    color: #f00;
    font-size:16px;
}
.homeList_view .homeList .item:hover .content-box .price{
}
.homeList_view .homeList .item .content-box .statistic{
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: flex-start;
    margin:10px 0 0;
}
.homeList_view .homeList .item:hover .content-box .statistic{
    color: #000;
}
.homeList_view .homeList .item .content-box .statistic .iconfont{
    color: inherit;
    margin: 0px 4px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .num{
    color: inherit;
}
.homeList_view .homeList .item .content-box .statistic .like{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .collect{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}
.homeList_view .homeList .item .content-box .statistic .clickNum{
    display: flex;
    align-items: center;
    color: inherit;
    font-size: 16px;
    margin: 0px 10px 0px 0px;
}

/* 更多 */
.homeList_view .homeList_more_view{
    position: absolute;
    top: 15px;
    right: 20px;
    cursor: pointer;
}
.homeList_view .homeList_more_view span{
}
.homeList_view .homeList_more_view .el-icon-d-arrow-right{
}
@media screen and (max-width: 1000px) {
    .recommend_list{
        grid-template-columns:repeat(2, minmax(0, 1fr));
    }
}
@media screen and (max-width: 600px) {
    .recommend_header{
        display:block;
    }
    .recommend_more{
        margin-top:10px;
    }
    .recommend_list{
        grid-template-columns:1fr;
    }
}

/* 首页布局优化 */
.home_box{
    gap: 24px;
    padding: 0 18px !important;
}
.recommend_view{
    margin-top: 26px !important;
    padding: 30px !important;
    border: 1px solid rgba(226, 232, 240, .9) !important;
    border-radius: 24px !important;
    background:
        radial-gradient(circle at 0% 0%, rgba(0, 118, 202, .12), transparent 32%),
        linear-gradient(135deg, rgba(255,255,255,.96), rgba(246,250,255,.96)) !important;
    box-shadow: 0 20px 42px rgba(15, 46, 87, .10) !important;
}
.recommend_title{
    font-size: 26px !important;
    color: #102a43 !important;
}
.recommend_subtitle{
    color: #62748a !important;
}
.recommend_more{
    padding: 8px 16px;
    border-radius: 999px;
    background: rgba(0, 118, 202, .08);
    transition: all .2s ease;
}
.recommend_more:hover{
    color: #fff;
    background: var(--theme);
}
.recommend_list{
    gap: 20px !important;
}
.recommend_item{
    border: 0 !important;
    border-radius: 18px !important;
    background: #fff !important;
    box-shadow: 0 12px 28px rgba(15, 46, 87, .08);
}
.recommend_img{
    height: 168px !important;
}
.recommend_content{
    padding: 16px 18px 18px !important;
}
.recommend_name{
    color: #102a43 !important;
}
.recommend_meta{
    display: inline-block;
    padding: 5px 10px;
    border-radius: 999px;
    color: var(--theme) !important;
    background: rgba(0, 118, 202, .08);
}
.homeList_view{
    margin: 0 auto 30px !important;
    padding: 34px 30px 38px !important;
    border: 1px solid rgba(226, 232, 240, .9) !important;
    border-radius: 24px;
    background: rgba(255,255,255,.96) !important;
    box-shadow: 0 20px 42px rgba(15, 46, 87, .10);
}
.homeList_view .homeList_title{
    position: static !important;
    width: 100%;
    margin-bottom: 18px;
}
.homeList_view .homeList_title:after,
.homeList_view .homeList_title span:before,
.homeList_view .homeList_title span:after{
    display: none !important;
}
.homeList_view .homeList_title span{
    min-width: auto !important;
    padding: 0 0 0 16px !important;
    border-radius: 0 !important;
    background: none !important;
    color: #102a43 !important;
    font-size: 26px !important;
    font-weight: 700;
}
.homeList_view .homeList_title span:before{
    display: block !important;
    left: 0 !important;
    top: 2px !important;
    width: 5px !important;
    height: 28px !important;
    border-radius: 6px !important;
    background: var(--theme) !important;
}
.homeList_view .categoryList{
    margin: 0 0 20px !important;
    gap: 10px;
}
.homeList_view .categoryList .item{
    margin: 0 !important;
    padding: 0 16px !important;
    border-radius: 999px;
    background: #f6f8fb !important;
    border: 1px solid #e5edf7 !important;
    transition: all .2s ease;
}
.homeList_view .categoryList .item:hover,
.homeList_view .categoryList .item.active{
    color: #fff !important;
    background: linear-gradient(135deg, var(--theme), #1d9bf0) !important;
    border-color: transparent !important;
    box-shadow: 0 8px 18px rgba(0, 118, 202, .20);
}
.homeList_view .homeList{
    width: 100% !important;
    display: grid !important;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 20px;
}
.homeList_view .homeList .item,
.homeList_view .homeList .item:nth-child(2n){
    width: auto !important;
    margin: 0 !important;
    padding: 0 !important;
    border: 0 !important;
    border-radius: 18px;
    background: #fff !important;
    box-shadow: 0 12px 28px rgba(15, 46, 87, .08);
    overflow: hidden;
    transition: all .25s ease;
}
.homeList_view .homeList .item:hover{
    transform: translateY(-4px);
    box-shadow: 0 18px 34px rgba(15, 46, 87, .14);
}
.homeList_view .homeList .item .img-box{
    width: 42% !important;
    height: 190px !important;
}
.homeList_view .homeList .item .content-box{
    width: 58% !important;
    padding: 20px !important;
}
.homeList_view .homeList .item .content-box .title:first-child{
    margin-bottom: 14px;
    color: #102a43;
    font-size: 18px;
    font-weight: 700;
}
.homeList_view .homeList .item .content-box .title:last-child{
    display: inline-block;
    width: auto;
    padding: 6px 12px;
    border-radius: 999px;
    color: var(--theme);
    background: rgba(0, 118, 202, .08);
}
.homeList_view .homeList_more_view{
    top: 34px !important;
    right: 30px !important;
    padding: 8px 16px;
    border-radius: 999px;
    color: var(--theme);
    background: rgba(0, 118, 202, .08);
}
.homeList_view .homeList_more_view:hover{
    color: #fff;
    background: var(--theme);
}
@media screen and (max-width: 900px) {
    .homeList_view .homeList{
        grid-template-columns: 1fr;
    }
}
@media screen and (max-width: 640px) {
    .homeList_view .homeList .item .img-box,
    .homeList_view .homeList .item .content-box{
        width: 100% !important;
    }
}
</style>