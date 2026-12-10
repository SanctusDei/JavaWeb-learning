# TIAS 管理系统

在 Linux 或 WSL 中，浏览器统一访问 <http://127.0.0.1:8090/>。Nginx 提供前端静态文件，并将 `/api/` 下的请求转发到同机的 Spring Boot 服务。例如，`GET /api/depts` 对应后端的 `GET /depts`。

## 项目目录

| 路径 | 用途 |
| --- | --- |
| `backend/` | Spring Boot Maven 模块，包含 Java 源码、测试和数据库配置 |
| `frontend/dist/` | 从原 `nginx-1.22.0-web/html/` 迁入的前端构建产物，可直接由 Nginx 提供 |
| `deploy/nginx/` | Linux x86-64 版 Nginx 1.22.0、配置和许可证 |
| `pom.xml` | 根目录 Maven 构建入口 |

## 启动后端

准备 JDK 17 或更高版本、Maven 和 MySQL。确认 `backend/src/main/resources/application.yaml` 中的连接信息可以访问 `tlias` 数据库的 `dept` 表。在项目根目录执行以下命令。

```sh
mvn package
java -jar backend/target/tlias-web-management-0.0.1-SNAPSHOT.jar --server.address=127.0.0.1 --server.port=8080
```

## 启动前端

另开终端，从项目根目录执行以下命令。保留 `-p "$PWD/"`，配置中的静态资源、日志和临时目录都相对于这个 Nginx 目录解析。

```sh
cd deploy/nginx
mkdir -p logs temp
./sbin/nginx -p "$PWD/" -t && ./sbin/nginx -p "$PWD/"
```

打开 <http://127.0.0.1:8090/> 访问前端。当前后端实现了部门列表查询，可以直接通过 Nginx 验证代理和数据库连接。

```sh
curl --noproxy '*' --fail http://127.0.0.1:8090/api/depts
```

查询成功时返回的 JSON 包含 `code: 1` 和部门数组 `data`。页面登录仍需后端提供 `POST /login`。

## 重载与停止

修改 `deploy/nginx/conf/nginx.conf` 后，在 `deploy/nginx/` 下执行 `./sbin/nginx -p "$PWD/" -t && ./sbin/nginx -p "$PWD/" -s reload`。在同一目录执行 `./sbin/nginx -p "$PWD/" -s quit` 可平滑停止 Nginx。在运行 Java 的终端按 Ctrl+C 可停止后端。
