export default (xAxisData,seriesData)=>{
  return  {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {
      show:true,
      bottom: '5',
      icon: 'roundRect',
      data: ['收款合同应收金额', '收款合同实际收入', '收款合同总额']
    },
    grid: {
      left: 15,
      right: 15,
      bottom: 35,
      top: 20,
      containLabel: true,
    },

    color: [
      "#41a0ff",
      "#54cb73",
      "#fbd44b",
    ],
    xAxis: {
      type: 'category',
      data:[...xAxisData]
      // data: ['xxxx零部件公司', 'xxxx物流公司', 'xxxx采购公司', 'xxxx配色公司', 'xxxx组装公司', 'xxxx销售公司', 'xxxx好好看公司']

    },
    yAxis: {
      type: 'value',
      data:[],
      splitLine: {
        show: true,
        lineStyle: {
          color: '#A1A7B3',
          type: 'dashed'
        }
      },

    },
    series: [...seriesData]
  }
}
