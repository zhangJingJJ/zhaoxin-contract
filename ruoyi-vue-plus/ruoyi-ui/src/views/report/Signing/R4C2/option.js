import echarts from "echarts";
export default (xAxisData=[],seriesData1=[],seriesData2=[])=>{
  //console.log(seriesData1,seriesData2)
  var fontColor = '#30eee9';
  return  {
    backgroundColor: '#fff',
    grid: {
      top: '18%',
      left: '8%',
      right: '3%',
      bottom: '10%',
      containLabel: true
    },
    tooltip: {
      show: true,
      trigger: 'axis',
    },
    legend: {
      show: true,
      x: '65%',
      y: '0',
      icon: 'stack',
      itemWidth: 15,
      itemHeight: 10,
      textStyle: {
        color: '#646464',
      },
      data: ['付款合同应付', '付款合同真实付款']
    },
    xAxis: [{
      type: 'category',
      boundaryGap: 1,
      axisLine: {
        show: false
      },
      axisLabel: {
        color: '#A1A7B3'
      },
      splitLine: {
        show: false
      },
      axisTick: {
        show: false
      },

      data: xAxisData
    }],
    yAxis: [{
      type: 'value',
      name: '',
      padding:5,
      // max: 1000,
      splitLine: {
        show: true,
        lineStyle: {
          color: '#A1A7B3',
          type: 'dashed'
        }
      },
      axisLine: {
        show: false
      },
      axisLabel: {
        show: true,
        margin: 10,
        textStyle: {
          color: '#A1A7B3'

        }
      },
      axisTick: {
        show: false
      }
    },

    ],
    series: [{
      name: '付款合同应付',
      type: 'line',
      smooth:true,
      stack: '总量',
      symbolSize: 0,
      itemStyle: {
        normal: {
          color:'#4293FD',
          lineStyle: {
            color: "#4293FD",
            width: 2
          },
        }
      },
      areaStyle: {
        normal: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            {
              offset: 0,
              color: 'rgba(19, 95, 172, 1)'
            },
            {
              offset: 1,
              color: 'rgba(112, 154, 195, 0.4)'
            }
          ], false),
        }
      },
      data: seriesData1
    },
      {
        name: '付款合同真实付款',
        type: 'line',
        smooth:true,
        stack: '总量',
        symbolSize: 0,
        itemStyle: {
          normal: {
            color: '#23D0C4',
            lineStyle: {
              color: "#23D0C4",
              width: 2
            },
          }
        },
        areaStyle: {
          normal: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              {
                offset: 0,
                color: 'rgba(50, 216, 205, 1)'
              },
              {
                offset: 1,
                color: 'rgba(35, 208, 196, 0.4)'
              }
            ], false),
          }
        },
        data: seriesData2
      },

    ]
  };

}
