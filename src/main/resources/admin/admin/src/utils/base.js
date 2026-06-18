const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot/",
            name: "springboot",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于Java的在线考试系统设计与实现"
        } 
    }
}
export default base
