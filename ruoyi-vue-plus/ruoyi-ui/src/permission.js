import router from './router'
import store from './store'
import { Message } from 'element-ui'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { isRelogin } from '@/utils/request'
import { getToken, setToken, removeToken } from '@/utils/auth'
import watermark from '@/utils/watermark'; //水印

NProgress.configure({ showSpinner: false })

const whiteList = ['/login', '/auth-redirect', '/bind', '/register', '/wxLogin', '/wxCallback']

router.beforeEach((to, from, next) => {
  NProgress.start()
  if(to.path === '/sso'){
    let token = to.query.token;
    let openPage = to.query.openPage;
    let busId = to.query.busId;
    if(token != undefined) {
        if(!openPage) {
          //要打开的页面
          openPage = "/";
        }
        if(!busId) {
          //要打开的数据
          busId = "";
        }
        //退出账号
        store.dispatch("FedLogOut").then(() => {
            setToken(token);
            next({ path: openPage, query: { busId: busId } });
            NProgress.done()
        });
    } 
  } else if (getToken()) {
    to.meta.title && store.dispatch('settings/setTitle', to.meta.title)
    /* has token*/
    if (to.path === '/login') {
      next({ path: '/' })
      NProgress.done()
    } else {
      if (store.getters.roles.length === 0) {
        isRelogin.show = true
        // 判断当前用户是否已拉取完user_info信息
        store.dispatch('GetInfo').then(() => {
          isRelogin.show = false
          store.dispatch('GenerateRoutes').then(accessRoutes => {
            // 根据roles权限生成可访问的路由表
            router.addRoutes(accessRoutes) // 动态添加可访问路由表
            next({ ...to, replace: true }) // hack方法 确保addRoutes已完成
          })
          if(store.state.user) {
            var username = store.state.user.userInfo.nickName;
            var userId = store.state.user.userInfo.userName;
            var jobNo = store.state.user.userInfo.jobNo == undefined? "":store.state.user.userInfo.jobNo;
            //当前年月日  yyyy-MM-dd格式
            var date = new Date();
            var year = date.getFullYear();
            var month = date.getMonth() + 1;
            var day = date.getDate();
            var nowDate = year + '年' + month + '月' + day + '日';
            var markText = username + "<br/>" + "工号：" + jobNo + "<br/>" + nowDate;
            //添加水印
            watermark.init({ watermark_txt: markText,
              watermark_width:260,  
              watermark_height:100,    
              watermark_alpha:0.05
            });
          }

          //判断是否获取了config
          if(store.state.settings.companyName) {
            //do nothing
          } else {
            store.dispatch('settings/getCompanyConfig')
          }

        }).catch(err => {
            store.dispatch('LogOut').then(() => {
              Message.error(err)
              next({ path: '/' })
            })
          })
      } else {
        next()
      }
    }
  } else {
    // 没有token
    if (whiteList.indexOf(to.path) !== -1) {
      // 在免登录白名单，直接进入
      next()
    } else {
      next(`/login?redirect=${to.fullPath}`) // 否则全部重定向到登录页
      NProgress.done()
    }
  }
})

router.afterEach(() => {
  NProgress.done()
})
