<script>
export default {
  name: 'MenuItem',
  functional: true,
  props: {
    icon: {
      type: String,
      default: ''
    },
    title: {
      type: String,
      default: ''
    },
    showNum: {
      type: String,
      default: ''
    },
    isTop: {
      type: Boolean,
      default: false
    },
    sidebar: {
      type:Object,
      default: () => {}
    }
  },
  render(h, context) {
    const { icon, title, showNum, isTop, sidebar } = context.props

    const vnodes = []
    var showIcon = icon;
    if(!showIcon) {
      showIcon = "#";
    }
    if (icon) {
      vnodes.push(<svg-icon icon-class={showIcon}/>)
    }

    if (title) {
      vnodes.push(<span slot='title'>{(title)}</span>)
      if (showNum && showNum != '0' && sidebar && sidebar.opened) {
        if(isTop) {
          //是不是顶级菜单
          vnodes.push(<div class='todo-count-top'>{showNum}</div>)
        } else {
          vnodes.push(<div class='todo-count'>{showNum}</div>)
        }
      }
    }

    return vnodes
  }
}
</script>
<style scoped>
.todo-count {
  position: absolute;
  right: 20px;
  top: 18px;
  background: #ff4949;
  color: #fff;
  border-radius: 10px;
  display: inline-block;
  font-size: 12px;
  height: 18px;
  line-height: 18px;
  padding: 0 6px;
  text-align: center;
}

.todo-count-top {
  position: absolute;
  right: 40px;
  top: 22px;
  background: #ff4949;
  color: #fff;
  border-radius: 10px;
  display: inline-block;
  font-size: 12px;
  height: 18px;
  line-height: 18px;
  padding: 0 6px;
  text-align: center;
}
</style>`
