[课程设计报告书.md](https://github.com/user-attachments/files/25737149/default.md)
# 校园外卖系统课程设计报告书

---

# 第一部分：软件需求规格说明书

## 1 引言

### 1.1 编写目的

本软件需求规格说明书旨在详细说明校园外卖系统的功能需求和非功能需求，为系统的设计、开发、测试和验收提供依据。本文档的预期读者包括：

- 项目管理人员
- 系统设计人员
- 软件开发人员
- 测试人员
- 用户代表

### 1.2 项目背景

随着互联网技术的快速发展和智能手机的普及，外卖服务已成为人们日常生活中不可或缺的一部分。在高校校园环境中，学生群体对外卖服务的需求日益增长。传统的电话订餐方式存在效率低下、信息不透明、支付不便等问题。因此，开发一套专门针对校园环境的外卖系统具有重要的现实意义。

本项目旨在开发一套校园外卖系统，为学生、商家、配送员和管理员提供一个便捷、高效、安全的在线订餐平台。系统采用B/S架构，基于Spring Boot框架开发，使用MySQL数据库存储数据，具有良好的可扩展性和维护性。

### 1.3 术语定义

| 术语 | 定义 |
|------|------|
| B/S架构 | 浏览器/服务器架构，用户通过浏览器访问服务器端的应用程序 |
| Spring Boot | 基于Spring框架的快速开发框架，简化了Spring应用的初始搭建和开发过程 |
| MyBatis | 一款优秀的持久层框架，支持自定义SQL、存储过程以及高级映射 |
| Thymeleaf | 现代的服务器端Java模板引擎，用于Web和独立环境 |
| CRUD | 创建(Create)、读取(Read)、更新(Update)、删除(Delete)四种基本数据库操作 |
| Session | 会话，用于在服务器端存储用户状态信息 |
| Cookie | 浏览器存储的小型数据文件，用于在客户端存储用户信息 |

### 1.4 参考资料

1. 《软件需求规格说明书编写指南》GB/T 8567-2006
2. 《计算机软件文档编制规范》GB/T 8567-2006
3. Spring Boot官方文档
4. MyBatis官方文档
5. MySQL数据库设计规范

---

## 2 系统概述

### 2.1 系统目标

校园外卖系统旨在实现以下目标：

1. **便捷订餐**：为学生用户提供便捷的在线浏览菜品、下单订餐服务
2. **高效管理**：为商家提供菜品管理、订单处理等功能
3. **配送跟踪**：为配送员提供订单配送管理功能
4. **系统监管**：为管理员提供用户管理、订单监控等后台管理功能
5. **信息透明**：实现订单状态实时更新，让用户随时了解订单进度

### 2.2 系统范围

本系统涵盖以下业务范围：

- 用户注册与登录认证
- 商家店铺与菜品管理
- 学生浏览、搜索、下单功能
- 订单全生命周期管理
- 配送员接单与配送管理
- 用户评价与留言功能
- 系统管理员后台管理

### 2.3 用户特点

系统涉及四类用户角色，各角色特点如下：

| 用户角色 | 特点描述 | 使用频率 |
|----------|----------|----------|
| 学生用户 | 主要是高校在校学生，熟悉网络操作，对用户体验要求较高，使用时间集中在用餐时段 | 高频使用 |
| 商家用户 | 校园周边餐饮商家，需要快速处理订单，关注订单管理和菜品管理效率 | 高频使用 |
| 配送员 | 负责订单配送，需要实时查看待配送订单，关注配送路线和效率 | 高频使用 |
| 管理员 | 系统维护人员，负责用户审核、数据监控等，使用频率相对较低 | 中频使用 |

---

## 3 系统功能需求

### 3.1 功能概述

校园外卖系统按照用户角色划分为四个主要功能模块：

1. **学生端功能模块**：注册登录、浏览店铺、搜索菜品、购物车、下单支付、订单管理、评价留言
2. **商家端功能模块**：店铺管理、菜品管理、订单处理、评价查看、留言回复
3. **配送员端功能模块**：待接单管理、配送中订单管理、配送记录查看
4. **管理员端功能模块**：用户管理、商家审核、订单监控、留言管理

### 3.2 学生端功能需求

#### 3.2.1 用户注册功能

**功能描述**：新用户通过注册功能创建系统账户。

**输入**：
- 用户名（必填，唯一性校验）
- 密码（必填，长度限制）
- 真实姓名（必填）
- 手机号（必填，格式校验）
- 邮箱（选填）

**处理流程**：
1. 用户填写注册表单
2. 系统验证用户名唯一性
3. 系统验证手机号格式
4. 系统对密码进行加密处理
5. 系统创建用户记录，状态设为"待审核"
6. 返回注册成功提示

**输出**：
- 注册成功/失败提示信息

**业务规则**：
- 用户名长度为3-20个字符
- 密码长度不少于6个字符
- 手机号需符合中国大陆手机号格式
- 新注册用户默认状态为"待审核"

#### 3.2.2 用户登录功能

**功能描述**：已注册用户通过登录功能进入系统。

**输入**：
- 用户名
- 密码

**处理流程**：
1. 用户输入用户名和密码
2. 系统验证用户名是否存在
3. 系统验证密码是否正确
4. 系统验证用户状态是否为"已审核"
5. 创建用户会话(Session)
6. 根据用户角色跳转到对应首页

**输出**：
- 登录成功后跳转到对应首页
- 登录失败返回错误提示

**业务规则**：
- 用户状态必须为"已审核"才能登录
- 连续登录失败次数限制（安全考虑）
- 会话超时自动退出

#### 3.2.3 浏览店铺功能

**功能描述**：学生用户浏览系统中的店铺列表和店铺详情。

**输入**：
- 无（默认显示所有营业中的店铺）

**处理流程**：
1. 系统查询所有状态为"营业中"的店铺
2. 按照评分或销量排序展示
3. 用户可点击店铺查看详情
4. 展示店铺基本信息、菜品列表、用户评价

**输出**：
- 店铺列表（包含店铺名称、图片、评分、销量）
- 店铺详情页（包含店铺信息、菜品分类、菜品列表）

**业务规则**：
- 只显示状态为"营业中"的店铺
- 店铺按评分降序排列
- 显示店铺平均评分

#### 3.2.4 搜索菜品功能

**功能描述**：学生用户通过关键词搜索菜品。

**输入**：
- 搜索关键词

**处理流程**：
1. 用户输入搜索关键词
2. 系统在菜品名称和描述中进行模糊匹配
3. 返回匹配的菜品列表
4. 显示菜品所属店铺信息

**输出**：
- 匹配的菜品列表
- 菜品所属店铺信息

**业务规则**：
- 搜索不区分大小写
- 支持菜品名称和描述的模糊搜索
- 只显示上架状态的菜品

#### 3.2.5 购物车功能

**功能描述**：学生用户管理购物车中的菜品。

**输入**：
- 菜品ID
- 数量

**处理流程**：
1. 用户选择菜品添加到购物车
2. 系统检查菜品库存
3. 更新购物车中的菜品数量
4. 计算购物车总价

**输出**：
- 购物车列表
- 购物车总价

**业务规则**：
- 同一店铺的菜品才能同时结算
- 菜品数量不能超过库存
- 菜品数量不能小于1

#### 3.2.6 下单功能

**功能描述**：学生用户提交订单。

**输入**：
- 购物车菜品列表
- 收货地址
- 联系人姓名
- 联系电话
- 订单备注（选填）

**处理流程**：
1. 用户确认订单信息
2. 系统生成唯一订单编号
3. 系统计算订单总金额（菜品金额+配送费）
4. 创建订单记录，状态为"待支付"
5. 扣减菜品库存
6. 清空购物车

**输出**：
- 订单创建成功提示
- 订单详情

**业务规则**：
- 订单编号格式：ORD + 8位随机字符
- 配送费固定为2元
- 订单创建后需在30分钟内支付

#### 3.2.7 订单支付功能

**功能描述**：学生用户支付订单。

**输入**：
- 订单ID

**处理流程**：
1. 用户选择待支付订单
2. 系统验证订单状态
3. 模拟支付过程
4. 更新订单状态为"待接单"
5. 记录支付时间

**输出**：
- 支付成功/失败提示

**业务规则**：
- 只有"待支付"状态的订单才能支付
- 支付成功后订单状态变为"待接单"

#### 3.2.8 订单管理功能

**功能描述**：学生用户查看和管理自己的订单。

**输入**：
- 订单状态筛选条件（选填）

**处理流程**：
1. 系统查询当前用户的所有订单
2. 按创建时间倒序排列
3. 支持按状态筛选
4. 显示订单基本信息

**输出**：
- 订单列表
- 订单详情

**业务规则**：
- 订单按创建时间倒序排列
- 支持取消待支付订单
- 支持确认收货

#### 3.2.9 评价功能

**功能描述**：学生用户对已完成订单进行评价。

**输入**：
- 订单ID
- 评分（1-5星）
- 评价内容
- 是否匿名

**处理流程**：
1. 用户选择已完成的订单
2. 填写评分和评价内容
3. 系统创建评价记录
4. 更新店铺平均评分

**输出**：
- 评价成功提示

**业务规则**：
- 只有已完成的订单才能评价
- 每个订单只能评价一次
- 评分范围为1-5星

#### 3.2.10 留言功能

**功能描述**：学生用户向商家发送留言。

**输入**：
- 商家ID
- 留言标题
- 留言内容

**处理流程**：
1. 用户填写留言表单
2. 系统创建留言记录
3. 商家可查看并回复留言

**输出**：
- 留言发送成功提示

**业务规则**：
- 留言标题不能为空
- 留言内容不能为空

### 3.3 商家端功能需求

#### 3.3.1 店铺管理功能

**功能描述**：商家管理自己的店铺信息。

**输入**：
- 店铺名称
- 店铺描述
- 店铺地址
- 联系电话
- 营业时间
- 店铺图片

**处理流程**：
1. 商家填写/修改店铺信息
2. 系统验证必填字段
3. 更新店铺信息

**输出**：
- 更新成功提示

**业务规则**：
- 店铺名称不能重复
- 可设置营业状态（营业中/休息中）

#### 3.3.2 菜品管理功能

**功能描述**：商家管理店铺的菜品。

**输入**：
- 菜品名称
- 菜品描述
- 菜品价格
- 原价
- 菜品图片
- 菜品分类
- 库存数量

**处理流程**：
1. 商家添加/编辑/删除菜品
2. 系统验证必填字段
3. 更新菜品信息

**输出**：
- 操作成功提示

**业务规则**：
- 菜品价格必须大于0
- 库存数量不能为负数
- 可设置菜品上架/下架状态

#### 3.3.3 订单处理功能

**功能描述**：商家处理用户订单。

**输入**：
- 订单ID
- 操作类型（接单/拒绝）

**处理流程**：
1. 商家查看待接单订单
2. 商家选择接单或拒绝
3. 系统更新订单状态
4. 记录操作时间

**输出**：
- 操作成功提示

**业务规则**：
- 只能处理"待接单"状态的订单
- 接单后订单状态变为"待配送"
- 拒绝后订单状态变为"已取消"

#### 3.3.4 评价查看功能

**功能描述**：商家查看用户对店铺的评价。

**输入**：
- 无

**处理流程**：
1. 系统查询店铺收到的所有评价
2. 按时间倒序展示
3. 商家可查看评价详情

**输出**：
- 评价列表
- 评价统计（平均评分、评价数量）

**业务规则**：
- 显示所有用户评价
- 支持按评分筛选

#### 3.3.5 留言回复功能

**功能描述**：商家回复用户留言。

**输入**：
- 留言ID
- 回复内容

**处理流程**：
1. 商家查看用户留言
2. 填写回复内容
3. 系统更新留言记录
4. 记录回复时间

**输出**：
- 回复成功提示

**业务规则**：
- 回复内容不能为空
- 已回复的留言标记为已处理

### 3.4 配送员端功能需求

#### 3.4.1 待接单管理功能

**功能描述**：配送员查看和接单。

**输入**：
- 订单ID

**处理流程**：
1. 系统查询状态为"待配送"的订单
2. 配送员选择订单接单
3. 系统更新订单状态为"配送中"
4. 绑定配送员信息

**输出**：
- 待配送订单列表
- 接单成功提示

**业务规则**：
- 只显示"待配送"状态的订单
- 接单后订单绑定当前配送员

#### 3.4.2 配送中订单管理功能

**功能描述**：配送员管理正在配送的订单。

**输入**：
- 订单ID
- 操作类型（送达/完成）

**处理流程**：
1. 配送员查看配送中订单
2. 确认送达目的地
3. 用户确认收货
4. 订单完成

**输出**：
- 配送中订单列表
- 操作成功提示

**业务规则**：
- 送达后订单状态变为"已送达"
- 用户确认后订单状态变为"已完成"

#### 3.4.3 配送记录功能

**功能描述**：配送员查看历史配送记录。

**输入**：
- 时间范围（选填）

**处理流程**：
1. 系统查询配送员的历史订单
2. 按时间倒序展示
3. 显示配送统计信息

**输出**：
- 配送记录列表
- 配送统计（总配送数、今日配送数）

**业务规则**：
- 显示所有已完成的配送记录
- 支持按时间筛选

### 3.5 管理员端功能需求

#### 3.5.1 用户管理功能

**功能描述**：管理员管理系统用户。

**输入**：
- 用户ID
- 操作类型（审核通过/审核拒绝/删除）

**处理流程**：
1. 管理员查看用户列表
2. 对用户进行审核或删除操作
3. 系统更新用户状态

**输出**：
- 用户列表
- 操作成功提示

**业务规则**：
- 新注册用户需要管理员审核
- 不能删除当前登录的管理员账号
- 删除用户前需检查是否有未完成订单

#### 3.5.2 商家审核功能

**功能描述**：管理员审核商家入驻申请。

**输入**：
- 商家ID
- 审核结果（通过/拒绝）

**处理流程**：
1. 管理员查看待审核商家
2. 审核商家资质
3. 更新商家状态

**输出**：
- 待审核商家列表
- 审核结果提示

**业务规则**：
- 商家注册后需管理员审核
- 审核通过后商家才能正常营业

#### 3.5.3 订单监控功能

**功能描述**：管理员监控系统中所有订单。

**输入**：
- 订单状态筛选（选填）

**处理流程**：
1. 系统查询所有订单
2. 按时间倒序展示
3. 管理员可查看订单详情

**输出**：
- 订单列表
- 订单详情

**业务规则**：
- 显示所有订单
- 支持按状态筛选
- 支持查看订单详情

#### 3.5.4 留言管理功能

**功能描述**：管理员管理系统留言。

**输入**：
- 留言ID
- 回复内容

**处理流程**：
1. 管理员查看所有留言
2. 可回复用户留言
3. 可删除不当留言

**输出**：
- 留言列表
- 操作成功提示

**业务规则**：
- 显示所有用户留言
- 管理员可回复或删除留言

---

## 4 系统非功能需求

### 4.1 性能需求

#### 4.1.1 响应时间

- 页面加载时间：普通页面加载时间不超过3秒
- 查询响应时间：简单查询响应时间不超过1秒
- 复杂查询响应时间：复杂查询响应时间不超过5秒
- 订单提交时间：订单提交处理时间不超过2秒

#### 4.1.2 并发处理

- 系统应支持至少100个用户同时在线
- 系统应支持至少50个并发请求
- 高峰时段（用餐时间）系统响应时间增加不超过50%

#### 4.1.3 数据处理能力

- 系统应支持存储至少10000条订单记录
- 系统应支持存储至少1000个菜品信息
- 系统应支持存储至少500个用户信息

### 4.2 安全需求

#### 4.2.1 身份认证

- 用户必须通过用户名密码认证才能访问系统
- 密码必须进行加密存储（使用BCrypt算法）
- 会话超时时间设置为30分钟
- 登录失败次数限制（5次失败后锁定账户）

#### 4.2.2 访问控制

- 系统实现基于角色的访问控制（RBAC）
- 不同角色用户只能访问授权的功能模块
- 敏感操作需要二次确认

#### 4.2.3 数据安全

- 敏感数据（密码）加密存储
- 数据库连接使用加密通道
- 定期备份数据库
- 防止SQL注入攻击

#### 4.2.4 网络安全

- 使用HTTPS协议传输数据
- Cookie设置HttpOnly属性
- 防止跨站脚本攻击（XSS）
- 防止跨站请求伪造（CSRF）

### 4.3 可用性需求

#### 4.3.1 用户界面

- 界面设计简洁美观，符合用户使用习惯
- 提供清晰的操作指引和帮助信息
- 错误提示信息准确、友好
- 支持主流浏览器（Chrome、Firefox、Edge）

#### 4.3.2 易用性

- 新用户能在10分钟内学会基本操作
- 常用功能操作步骤不超过3步
- 提供搜索功能方便用户查找信息

#### 4.3.3 可访问性

- 系统应支持不同分辨率的显示设备
- 界面字体大小适中，易于阅读
- 重要操作按钮明显突出

### 4.4 可维护性需求

#### 4.4.1 代码规范

- 遵循Java编码规范
- 代码注释清晰完整
- 使用版本控制系统管理代码

#### 4.4.2 系统架构

- 采用分层架构设计
- 模块之间低耦合高内聚
- 便于功能扩展和维护

#### 4.4.3 日志管理

- 记录系统运行日志
- 记录用户操作日志
- 记录错误日志便于问题排查

### 4.5 可扩展性需求

#### 4.5.1 功能扩展

- 系统架构支持新功能模块的添加
- 数据库设计预留扩展字段

#### 4.5.2 性能扩展

- 支持水平扩展
- 支持数据库读写分离

### 4.6 兼容性需求

#### 4.6.1 操作系统兼容

- 支持Windows、Linux、MacOS等主流操作系统

#### 4.6.2 浏览器兼容

- 支持Chrome 80+、Firefox 75+、Edge 80+等主流浏览器

#### 4.6.3 数据库兼容

- 使用MySQL 8.0及以上版本

---

## 5 系统约束

### 5.1 技术约束

- 开发语言：Java 8及以上版本
- 开发框架：Spring Boot 2.7.x
- 模板引擎：Thymeleaf
- 数据库：MySQL 8.0
- 持久层框架：MyBatis
- 前端技术：HTML5、CSS3、JavaScript

### 5.2 业务约束

- 配送范围限制在校园内
- 订单支付方式为在线支付（模拟）
- 配送费固定为2元

### 5.3 法规约束

- 系统需遵守《中华人民共和国网络安全法》
- 用户信息收集和使用需遵守相关隐私保护法规
- 食品安全信息需符合相关法规要求

---

## 6 需求优先级

### 6.1 高优先级需求

| 需求编号 | 需求名称 | 优先级 | 说明 |
|----------|----------|--------|------|
| REQ-001 | 用户注册登录 | 高 | 系统基础功能 |
| REQ-002 | 店铺浏览 | 高 | 核心业务功能 |
| REQ-003 | 菜品搜索 | 高 | 核心业务功能 |
| REQ-004 | 购物车管理 | 高 | 核心业务功能 |
| REQ-005 | 订单提交 | 高 | 核心业务功能 |
| REQ-006 | 订单支付 | 高 | 核心业务功能 |
| REQ-007 | 订单管理 | 高 | 核心业务功能 |

### 6.2 中优先级需求

| 需求编号 | 需求名称 | 优先级 | 说明 |
|----------|----------|--------|------|
| REQ-008 | 菜品管理 | 中 | 商家核心功能 |
| REQ-009 | 订单处理 | 中 | 商家核心功能 |
| REQ-010 | 配送接单 | 中 | 配送员核心功能 |
| REQ-011 | 用户评价 | 中 | 用户体验功能 |
| REQ-012 | 用户管理 | 中 | 管理员功能 |

### 6.3 低优先级需求

| 需求编号 | 需求名称 | 优先级 | 说明 |
|----------|----------|--------|------|
| REQ-013 | 留言功能 | 低 | 辅助功能 |
| REQ-014 | 数据统计 | 低 | 管理功能 |
| REQ-015 | 评价回复 | 低 | 辅助功能 |

---

## 7 验收标准

### 7.1 功能验收标准

- 所有功能需求均已实现
- 所有功能测试用例通过
- 无严重和重大缺陷

### 7.2 性能验收标准

- 页面加载时间符合要求
- 并发测试通过
- 数据处理能力达标

### 7.3 安全验收标准

- 安全测试通过
- 无安全漏洞
- 数据加密存储

---

# 第二部分：软件设计说明书

## 1 引言

### 1.1 编写目的

本软件设计说明书旨在详细描述校园外卖系统的设计方案，包括系统架构设计、模块设计、数据库设计和用户界面设计。本文档为系统的详细设计和编码实现提供指导，预期读者包括：

- 系统设计人员
- 软件开发人员
- 测试人员
- 项目管理人员

### 1.2 项目背景

校园外卖系统是一个基于B/S架构的在线订餐平台，为学生、商家、配送员和管理员提供便捷的服务。系统采用Spring Boot框架开发，使用MySQL数据库，具有良好的可扩展性和维护性。

### 1.3 术语定义

| 术语 | 定义 |
|------|------|
| MVC | 模型-视图-控制器架构模式 |
| DAO | 数据访问对象，用于封装数据库操作 |
| Service | 业务逻辑层，处理业务规则 |
| Controller | 控制器层，处理用户请求 |
| Entity | 实体类，对应数据库表结构 |
| Mapper | MyBatis映射器，定义SQL操作 |

### 1.4 参考资料

1. 《软件设计说明书编写指南》GB/T 8567-2006
2. Spring Boot官方文档
3. MyBatis官方文档
4. MySQL数据库设计规范

---

## 2 系统架构设计

### 2.1 总体架构

校园外卖系统采用经典的分层架构设计，分为表示层、业务逻辑层和数据访问层三个层次。

```
┌─────────────────────────────────────────────────────────────┐
│                        表示层 (View)                         │
│                    Thymeleaf Templates                       │
├─────────────────────────────────────────────────────────────┤
│                      控制层 (Controller)                     │
│    StudentController | ShopController | DeliveryController  │
│                    AdminController | AuthController         │
├─────────────────────────────────────────────────────────────┤
│                      业务层 (Service)                        │
│                      UserService                            │
├─────────────────────────────────────────────────────────────┤
│                      数据层 (Mapper)                         │
│   UserMapper | ShopMapper | DishMapper | OrderMapper        │
│   CommentMapper | MessageMapper | DeliveryMapper            │
├─────────────────────────────────────────────────────────────┤
│                      数据库 (Database)                       │
│                         MySQL 8.0                           │
└─────────────────────────────────────────────────────────────┘
```

### 2.2 技术架构

| 层次 | 技术选型 | 说明 |
|------|----------|------|
| 表示层 | Thymeleaf + HTML5 + CSS3 + JavaScript | 页面渲染和用户交互 |
| 控制层 | Spring MVC | 处理HTTP请求和响应 |
| 业务层 | Spring Boot | 业务逻辑处理 |
| 数据层 | MyBatis | 数据持久化操作 |
| 数据库 | MySQL 8.0 | 数据存储 |

### 2.3 系统部署架构

```
┌─────────────────┐
│   用户浏览器     │
└────────┬────────┘
         │ HTTP/HTTPS
         ▼
┌─────────────────┐
│   Tomcat服务器   │
│  (Spring Boot)  │
└────────┬────────┘
         │ JDBC
         ▼
┌─────────────────┐
│   MySQL数据库    │
└─────────────────┘
```

---

## 3 模块设计

### 3.1 模块概述

系统按照功能划分为以下主要模块：

| 模块名称 | 功能描述 | 主要类 |
|----------|----------|--------|
| 用户认证模块 | 用户注册、登录、登出 | AuthController |
| 学生模块 | 浏览店铺、下单、订单管理 | StudentController |
| 商家模块 | 店铺管理、菜品管理、订单处理 | ShopController |
| 配送员模块 | 接单、配送管理 | DeliveryController |
| 管理员模块 | 用户管理、订单监控 | AdminController |

### 3.2 用户认证模块设计

#### 3.2.1 模块功能

- 用户注册
- 用户登录
- 用户登出
- 会话管理

#### 3.2.2 类设计

**AuthController类**

```java
@Controller
public class AuthController {
    
    @GetMapping("/login")
    public String loginPage();
    
    @PostMapping("/login")
    public String login(String username, String password, HttpSession session);
    
    @GetMapping("/register")
    public String registerPage();
    
    @PostMapping("/register")
    public String register(User user);
    
    @GetMapping("/logout")
    public String logout(HttpSession session);
}
```

#### 3.2.3 流程设计

**登录流程图：**

```
开始
  │
  ▼
输入用户名密码
  │
  ▼
验证用户名是否存在 ──否──→ 返回错误提示
  │是
  ▼
验证密码是否正确 ──否──→ 返回错误提示
  │是
  ▼
验证用户状态 ──未审核──→ 返回错误提示
  │已审核
  ▼
创建Session
  │
  ▼
根据角色跳转首页
  │
  ▼
结束
```

### 3.3 学生模块设计

#### 3.3.1 模块功能

- 浏览店铺列表
- 查看店铺详情
- 搜索菜品
- 购物车管理
- 提交订单
- 订单支付
- 订单管理
- 评价订单
- 留言功能

#### 3.3.2 类设计

**StudentController类**

```java
@Controller
@RequestMapping("/student")
public class StudentController {
    
    @GetMapping("")
    public String index(HttpSession session, Model model);
    
    @GetMapping("/shop/{id}")
    public String shopDetail(@PathVariable Long id, Model model);
    
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model);
    
    @PostMapping("/cart/add")
    @ResponseBody
    public Map<String, Object> addToCart(@RequestBody CartItem item, HttpSession session);
    
    @GetMapping("/cart")
    public String cartPage(HttpSession session, Model model);
    
    @PostMapping("/order/create")
    @ResponseBody
    public Map<String, Object> createOrder(@RequestBody OrderRequest request, HttpSession session);
    
    @GetMapping("/orders")
    public String orderList(HttpSession session, Model model);
    
    @PostMapping("/order/pay/{id}")
    @ResponseBody
    public Map<String, Object> payOrder(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/order/cancel/{id}")
    @ResponseBody
    public Map<String, Object> cancelOrder(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/order/confirm/{id}")
    @ResponseBody
    public Map<String, Object> confirmOrder(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/comment")
    @ResponseBody
    public Map<String, Object> addComment(@RequestBody CommentRequest request, HttpSession session);
    
    @PostMapping("/message")
    @ResponseBody
    public Map<String, Object> sendMessage(@RequestBody MessageRequest request, HttpSession session);
}
```

#### 3.3.3 流程设计

**下单流程图：**

```
开始
  │
  ▼
浏览店铺/搜索菜品
  │
  ▼
添加菜品到购物车
  │
  ▼
确认购物车商品
  │
  ▼
填写收货信息
  │
  ▼
提交订单
  │
  ▼
生成订单号
  │
  ▼
扣减库存
  │
  ▼
订单状态=待支付
  │
  ▼
支付订单
  │
  ▼
订单状态=待接单
  │
  ▼
结束
```

### 3.4 商家模块设计

#### 3.4.1 模块功能

- 店铺信息管理
- 菜品管理（增删改查）
- 订单处理（接单/拒绝）
- 评价查看
- 留言管理

#### 3.4.2 类设计

**ShopController类**

```java
@Controller
@RequestMapping("/shop")
public class ShopController {
    
    @GetMapping("")
    public String index(HttpSession session, Model model);
    
    @GetMapping("/dishes")
    public String dishList(HttpSession session, Model model);
    
    @PostMapping("/dish/add")
    @ResponseBody
    public Map<String, Object> addDish(@RequestBody Dish dish, HttpSession session);
    
    @PostMapping("/dish/update")
    @ResponseBody
    public Map<String, Object> updateDish(@RequestBody Dish dish, HttpSession session);
    
    @PostMapping("/dish/delete/{id}")
    @ResponseBody
    public Map<String, Object> deleteDish(@PathVariable Long id, HttpSession session);
    
    @GetMapping("/orders")
    public String orderList(HttpSession session, Model model);
    
    @PostMapping("/order/accept/{id}")
    @ResponseBody
    public Map<String, Object> acceptOrder(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/order/reject/{id}")
    @ResponseBody
    public Map<String, Object> rejectOrder(@PathVariable Long id, HttpSession session);
    
    @GetMapping("/comments")
    public String commentList(HttpSession session, Model model);
    
    @GetMapping("/messages")
    public String messageList(HttpSession session, Model model);
    
    @PostMapping("/message/reply/{id}")
    @ResponseBody
    public Map<String, Object> replyMessage(@PathVariable Long id, @RequestParam String reply, HttpSession session);
}
```

### 3.5 配送员模块设计

#### 3.5.1 模块功能

- 查看待接单订单
- 接单配送
- 确认送达
- 配送记录查看

#### 3.5.2 类设计

**DeliveryController类**

```java
@Controller
@RequestMapping("/delivery")
public class DeliveryController {
    
    @GetMapping("")
    public String index(HttpSession session, Model model);
    
    @GetMapping("/orders")
    public String pendingOrders(HttpSession session, Model model);
    
    @PostMapping("/accept/{id}")
    @ResponseBody
    public Map<String, Object> acceptOrder(@PathVariable Long id, HttpSession session);
    
    @GetMapping("/records")
    public String deliveryRecords(HttpSession session, Model model);
    
    @PostMapping("/arrive/{id}")
    @ResponseBody
    public Map<String, Object> confirmArrive(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/complete/{id}")
    @ResponseBody
    public Map<String, Object> completeOrder(@PathVariable Long id, HttpSession session);
}
```

### 3.6 管理员模块设计

#### 3.6.1 模块功能

- 用户管理（审核、删除）
- 商家审核
- 订单监控
- 留言管理

#### 3.6.2 类设计

**AdminController类**

```java
@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @GetMapping("")
    public String index(HttpSession session, Model model);
    
    @GetMapping("/users")
    public String userList(HttpSession session, Model model);
    
    @PostMapping("/user/approve/{id}")
    @ResponseBody
    public String approveUser(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/user/reject/{id}")
    @ResponseBody
    public String rejectUser(@PathVariable Long id, HttpSession session);
    
    @PostMapping("/user/delete/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable Long id, HttpSession session);
    
    @GetMapping("/orders")
    public String orderList(HttpSession session, Model model);
    
    @GetMapping("/order/{id}")
    public String orderDetail(@PathVariable Long id, HttpSession session, Model model);
    
    @GetMapping("/messages")
    public String messageList(HttpSession session, Model model);
    
    @PostMapping("/message/reply/{id}")
    @ResponseBody
    public String replyMessage(@PathVariable Long id, @RequestParam String reply, HttpSession session);
    
    @PostMapping("/message/delete/{id}")
    @ResponseBody
    public String deleteMessage(@PathVariable Long id, HttpSession session);
}
```

### 3.7 服务层设计

#### 3.7.1 UserService服务类

**功能描述**：提供用户相关的业务逻辑处理。

```java
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public boolean register(User user) {
        // 检查用户名是否存在
        // 密码加密
        // 设置默认状态
        // 保存用户
    }
    
    public User login(String username, String password) {
        // 验证用户名密码
        // 检查用户状态
        // 返回用户信息
    }
    
    public boolean updateStatus(Long id, Integer status) {
        // 更新用户状态
    }
    
    public List<User> getAllUsers() {
        // 获取所有用户
    }
    
    public User getUserById(Long id) {
        // 根据ID获取用户
    }
}
```

#### 3.7.2 数据访问层设计

**UserMapper接口**

```java
@Mapper
public interface UserMapper {
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(String username);
    
    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);
    
    @Select("SELECT * FROM user ORDER BY create_time DESC")
    List<User> selectAll();
    
    @Insert("INSERT INTO user (username, password, role, real_name, phone, email, status) " +
            "VALUES (#{username}, #{password}, #{role}, #{realName}, #{phone}, #{email}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    @Update("UPDATE user SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);
}
```

**OrderMapper接口**

```java
@Mapper
public interface OrderMapper {
    
    @Select("SELECT * FROM `order` WHERE id = #{id}")
    @Results({...})
    Order selectById(Long id);
    
    @Select("SELECT * FROM `order` WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Order> selectByUserId(Long userId);
    
    @Select("SELECT * FROM `order` WHERE shop_id = #{shopId} ORDER BY create_time DESC")
    List<Order> selectByShopId(Long shopId);
    
    @Select("SELECT * FROM `order` WHERE status = #{status} ORDER BY create_time DESC")
    List<Order> selectByStatus(Integer status);
    
    @Select("SELECT * FROM `order` ORDER BY create_time DESC")
    List<Order> selectAllOrders();
    
    @Insert("INSERT INTO `order` (...) VALUES (...)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);
    
    @Update("UPDATE `order` SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
```

**ShopMapper接口**

```java
@Mapper
public interface ShopMapper {
    
    @Select("SELECT * FROM shop WHERE id = #{id}")
    Shop selectById(Long id);
    
    @Select("SELECT * FROM shop WHERE user_id = #{userId}")
    Shop selectByUserId(Long userId);
    
    @Select("SELECT * FROM shop WHERE status = 1 ORDER BY rating DESC")
    List<Shop> selectActiveShops();
    
    @Insert("INSERT INTO shop (...) VALUES (...)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Shop shop);
    
    @Update("UPDATE shop SET ... WHERE id = #{id}")
    int update(Shop shop);
}
```

**DishMapper接口**

```java
@Mapper
public interface DishMapper {
    
    @Select("SELECT * FROM dish WHERE id = #{id}")
    Dish selectById(Long id);
    
    @Select("SELECT * FROM dish WHERE shop_id = #{shopId} ORDER BY create_time DESC")
    List<Dish> selectByShopId(Long shopId);
    
    @Select("SELECT * FROM dish WHERE dish_name LIKE CONCAT('%', #{keyword}, '%')")
    List<Dish> searchByKeyword(String keyword);
    
    @Insert("INSERT INTO dish (...) VALUES (...)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Dish dish);
    
    @Update("UPDATE dish SET stock = stock - #{quantity} WHERE id = #{id}")
    int decreaseStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    
    @Delete("DELETE FROM dish WHERE id = #{id}")
    int deleteById(Long id);
}
```

### 3.8 模块间交互设计

#### 3.8.1 订单处理流程

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│   学生端    │     │   商家端    │     │  配送员端   │     │   数据库    │
└──────┬──────┘     └──────┬──────┘     └──────┬──────┘     └──────┬──────┘
       │                   │                   │                   │
       │  1.提交订单       │                   │                   │
       │──────────────────────────────────────────────────────────►│
       │                   │                   │                   │
       │  2.支付订单       │                   │                   │
       │──────────────────────────────────────────────────────────►│
       │                   │                   │                   │
       │                   │  3.接收新订单通知 │                   │
       │                   │◄──────────────────────────────────────│
       │                   │                   │                   │
       │                   │  4.接单           │                   │
       │                   │──────────────────────────────────────►│
       │                   │                   │                   │
       │                   │                   │  5.接收待配送订单 │
       │                   │                   │◄──────────────────│
       │                   │                   │                   │
       │                   │                   │  6.接单配送       │
       │                   │                   │──────────────────►│
       │                   │                   │                   │
       │  7.订单状态更新   │                   │                   │
       │◄──────────────────────────────────────────────────────────│
       │                   │                   │                   │
       │  8.确认收货       │                   │                   │
       │──────────────────────────────────────────────────────────►│
       │                   │                   │                   │
       ▼                   ▼                   ▼                   ▼
```

#### 3.8.2 模块依赖关系

```
                    ┌─────────────────┐
                    │   AuthController │
                    │   (认证模块)     │
                    └────────┬────────┘
                             │
           ┌─────────────────┼─────────────────┐
           │                 │                 │
           ▼                 ▼                 ▼
┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐
│StudentController│ │ ShopController  │ │DeliveryController│
│   (学生模块)    │ │   (商家模块)    │ │  (配送员模块)    │
└────────┬────────┘ └────────┬────────┘ └────────┬────────┘
         │                   │                   │
         └─────────────────┬─┴───────────────────┘
                           │
                           ▼
                    ┌─────────────────┐
                    │   UserService   │
                    │   (服务层)       │
                    └────────┬────────┘
                             │
           ┌─────────────────┼─────────────────┐
           │                 │                 │
           ▼                 ▼                 ▼
┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐
│   UserMapper    │ │  OrderMapper    │ │   DishMapper    │
│   (用户数据)    │ │   (订单数据)    │ │   (菜品数据)     │
└────────┬────────┘ └────────┬────────┘ └────────┬────────┘
         │                   │                   │
         └─────────────────┬─┴───────────────────┘
                           │
                           ▼
                    ┌─────────────────┐
                    │     MySQL       │
                    │    (数据库)      │
                    └─────────────────┘
```

### 3.9 实体类设计

#### 3.9.1 实体类关系图

```
┌─────────────────────────────────────────────────────────────────────────┐
│                              实体类关系图                                │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                         │
│   ┌─────────┐         ┌─────────┐         ┌─────────┐                  │
│   │  User   │1      1 │  Shop   │1      * │  Dish   │                  │
│   │─────────│─────────│─────────│─────────│─────────│                  │
│   │ id      │         │ id      │         │ id      │                  │
│   │ username│         │ user_id │         │ shop_id │                  │
│   │ password│         │shop_name│         │dish_name│                  │
│   │ role    │         │ rating  │         │ price   │                  │
│   │ realName│         │ status  │         │ stock   │                  │
│   └────┬────┘         └────┬────┘         └────┬────┘                  │
│        │                   │                   │                       │
│        │ 1                 │ 1                 │ *                     │
│        │                   │                   │                       │
│        │    ┌──────────────┼───────────────────┘                       │
│        │    │              │                                           │
│        ▼    ▼              ▼                                           │
│   ┌─────────────┐    ┌─────────────┐                                  │
│   │  Delivery   │    │   Order     │                                  │
│   │─────────────│    │─────────────│                                  │
│   │ id          │    │ id          │                                  │
│   │ user_id     │    │ order_no    │                                  │
│   │ work_no     │    │ user_id     │                                  │
│   │ rating      │    │ shop_id     │                                  │
│   └─────────────┘    │ delivery_id │                                  │
│                      │ status      │                                  │
│                      └──────┬──────┘                                  │
│                             │                                         │
│                             │ 1                                       │
│                             │                                         │
│                             ▼                                         │
│                      ┌─────────────┐    ┌─────────────┐              │
│                      │ OrderItem   │* 1 │   Comment   │              │
│                      │─────────────│    │─────────────│              │
│                      │ id          │    │ id          │              │
│                      │ order_id    │    │ order_id    │              │
│                      │ dish_id     │    │ rating      │              │
│                      │ quantity    │    │ content     │              │
│                      └─────────────┘    └─────────────┘              │
│                                                                         │
└─────────────────────────────────────────────────────────────────────────┘
```

#### 3.9.2 实体类详细设计

**User实体类**

```java
@Data
public class User {
    private Long id;              // 主键ID
    private String username;      // 用户名
    private String password;      // 密码（加密）
    private String role;          // 角色：student/shop/delivery/admin
    private String realName;      // 真实姓名
    private String phone;         // 手机号
    private String email;         // 邮箱
    private String avatar;        // 头像URL
    private Integer status;       // 状态：0-待审核，1-已审核，2-已拒绝
    private LocalDateTime createTime;  // 创建时间
    private LocalDateTime updateTime;  // 更新时间
}
```

**Order实体类**

```java
@Data
public class Order {
    private Long id;              // 主键ID
    private String orderNo;       // 订单编号
    private Long userId;          // 用户ID
    private Long shopId;          // 店铺ID
    private Long deliveryId;      // 配送员ID
    private BigDecimal totalAmount;    // 订单总金额
    private BigDecimal deliveryFee;    // 配送费
    private String remark;        // 订单备注
    private String address;       // 配送地址
    private String contactName;   // 联系人
    private String contactPhone;  // 联系电话
    private Integer status;       // 订单状态
    private Integer payStatus;    // 支付状态
    private LocalDateTime payTime;      // 支付时间
    private LocalDateTime acceptTime;   // 接单时间
    private LocalDateTime deliveryTime; // 配送时间
    private LocalDateTime arriveTime;   // 送达时间
    private LocalDateTime completeTime; // 完成时间
    private LocalDateTime cancelTime;   // 取消时间
    private String cancelReason;  // 取消原因
    private LocalDateTime createTime;   // 创建时间
    private LocalDateTime updateTime;   // 更新时间
    
    // 关联信息
    private User user;
    private Shop shop;
    private Delivery delivery;
    private List<OrderItem> orderItems;
}
```

---

## 4 数据库设计

### 4.1 数据库概述

数据库名称：campus_takeout
数据库版本：MySQL 8.0
字符集：utf8mb4
排序规则：utf8mb4_general_ci

### 4.2 数据表设计

#### 4.2.1 用户表（user）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| username | VARCHAR(50) | 否 | - | 用户名（唯一） |
| password | VARCHAR(255) | 否 | - | 密码（加密存储） |
| role | VARCHAR(20) | 否 | - | 角色（student/shop/delivery/admin） |
| real_name | VARCHAR(50) | 否 | - | 真实姓名 |
| phone | VARCHAR(20) | 是 | NULL | 手机号 |
| email | VARCHAR(100) | 是 | NULL | 邮箱 |
| avatar | VARCHAR(255) | 是 | NULL | 头像URL |
| status | INT | 否 | 0 | 状态（0-待审核，1-已审核，2-已拒绝） |
| create_time | DATETIME | 否 | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | 是 | NULL | 更新时间 |

**建表语句：**

```sql
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '密码',
  `role` VARCHAR(20) NOT NULL COMMENT '角色',
  `real_name` VARCHAR(50) NOT NULL COMMENT '真实姓名',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像',
  `status` INT NOT NULL DEFAULT '0' COMMENT '状态',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

#### 4.2.2 店铺表（shop）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| user_id | BIGINT | 否 | - | 关联用户ID |
| shop_name | VARCHAR(100) | 否 | - | 店铺名称 |
| shop_desc | VARCHAR(500) | 是 | NULL | 店铺描述 |
| shop_address | VARCHAR(200) | 是 | NULL | 店铺地址 |
| shop_phone | VARCHAR(20) | 是 | NULL | 联系电话 |
| shop_image | VARCHAR(255) | 是 | NULL | 店铺图片 |
| business_hours | VARCHAR(100) | 是 | NULL | 营业时间 |
| rating | DECIMAL(2,1) | 否 | 5.0 | 店铺评分 |
| sales_count | INT | 否 | 0 | 销量 |
| category | VARCHAR(50) | 是 | NULL | 分类 |
| status | INT | 否 | 0 | 状态（0-休息中，1-营业中） |

**建表语句：**

```sql
CREATE TABLE `shop` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `shop_name` VARCHAR(100) NOT NULL COMMENT '店铺名称',
  `shop_desc` VARCHAR(500) DEFAULT NULL COMMENT '店铺描述',
  `shop_address` VARCHAR(200) DEFAULT NULL COMMENT '店铺地址',
  `shop_phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `shop_image` VARCHAR(255) DEFAULT NULL COMMENT '店铺图片',
  `business_hours` VARCHAR(100) DEFAULT NULL COMMENT '营业时间',
  `rating` DECIMAL(2,1) NOT NULL DEFAULT '5.0' COMMENT '评分',
  `sales_count` INT NOT NULL DEFAULT '0' COMMENT '销量',
  `category` VARCHAR(50) DEFAULT NULL COMMENT '分类',
  `status` INT NOT NULL DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店铺表';
```

#### 4.2.3 菜品表（dish）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| shop_id | BIGINT | 否 | - | 关联店铺ID |
| dish_name | VARCHAR(100) | 否 | - | 菜品名称 |
| dish_desc | VARCHAR(500) | 是 | NULL | 菜品描述 |
| price | DECIMAL(10,2) | 否 | - | 菜品价格 |
| original_price | DECIMAL(10,2) | 是 | NULL | 原价 |
| dish_image | VARCHAR(255) | 是 | NULL | 菜品图片 |
| category | VARCHAR(50) | 是 | NULL | 分类 |
| stock | INT | 否 | 0 | 库存 |
| sales_count | INT | 否 | 0 | 销量 |
| status | INT | 否 | 1 | 状态（0-下架，1-上架） |
| create_time | DATETIME | 否 | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | 是 | NULL | 更新时间 |

**建表语句：**

```sql
CREATE TABLE `dish` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `shop_id` BIGINT NOT NULL COMMENT '店铺ID',
  `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `dish_desc` VARCHAR(500) DEFAULT NULL COMMENT '菜品描述',
  `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
  `original_price` DECIMAL(10,2) DEFAULT NULL COMMENT '原价',
  `dish_image` VARCHAR(255) DEFAULT NULL COMMENT '菜品图片',
  `category` VARCHAR(50) DEFAULT NULL COMMENT '分类',
  `stock` INT NOT NULL DEFAULT '0' COMMENT '库存',
  `sales_count` INT NOT NULL DEFAULT '0' COMMENT '销量',
  `status` INT NOT NULL DEFAULT '1' COMMENT '状态',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_shop_id` (`shop_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';
```

#### 4.2.4 订单表（order）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| order_no | VARCHAR(50) | 否 | - | 订单编号 |
| user_id | BIGINT | 否 | - | 用户ID |
| shop_id | BIGINT | 否 | - | 店铺ID |
| delivery_id | BIGINT | 是 | NULL | 配送员ID |
| total_amount | DECIMAL(10,2) | 否 | - | 订单总金额 |
| delivery_fee | DECIMAL(10,2) | 否 | 2.00 | 配送费 |
| remark | VARCHAR(500) | 是 | NULL | 订单备注 |
| address | VARCHAR(200) | 否 | - | 配送地址 |
| contact_name | VARCHAR(50) | 否 | - | 联系人 |
| contact_phone | VARCHAR(20) | 否 | - | 联系电话 |
| status | INT | 否 | 0 | 订单状态 |
| pay_status | INT | 否 | 0 | 支付状态 |
| pay_time | DATETIME | 是 | NULL | 支付时间 |
| accept_time | DATETIME | 是 | NULL | 接单时间 |
| delivery_time | DATETIME | 是 | NULL | 配送时间 |
| arrive_time | DATETIME | 是 | NULL | 送达时间 |
| complete_time | DATETIME | 是 | NULL | 完成时间 |
| cancel_time | DATETIME | 是 | NULL | 取消时间 |
| cancel_reason | VARCHAR(200) | 是 | NULL | 取消原因 |
| create_time | DATETIME | 否 | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | 是 | NULL | 更新时间 |

**订单状态说明：**

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 0 | 待支付 | 订单已创建，等待支付 |
| 1 | 待接单 | 已支付，等待商家接单 |
| 2 | 待配送 | 商家已接单，等待配送员接单 |
| 3 | 配送中 | 配送员已接单，正在配送 |
| 4 | 已送达 | 已送达目的地 |
| 5 | 已完成 | 用户已确认收货 |
| 6 | 已取消 | 订单已取消 |

**建表语句：**

```sql
CREATE TABLE `order` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` VARCHAR(50) NOT NULL COMMENT '订单编号',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `shop_id` BIGINT NOT NULL COMMENT '店铺ID',
  `delivery_id` BIGINT DEFAULT NULL COMMENT '配送员ID',
  `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
  `delivery_fee` DECIMAL(10,2) NOT NULL DEFAULT '2.00' COMMENT '配送费',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '订单备注',
  `address` VARCHAR(200) NOT NULL COMMENT '配送地址',
  `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `status` INT NOT NULL DEFAULT '0' COMMENT '订单状态',
  `pay_status` INT NOT NULL DEFAULT '0' COMMENT '支付状态',
  `pay_time` DATETIME DEFAULT NULL COMMENT '支付时间',
  `accept_time` DATETIME DEFAULT NULL COMMENT '接单时间',
  `delivery_time` DATETIME DEFAULT NULL COMMENT '配送时间',
  `arrive_time` DATETIME DEFAULT NULL COMMENT '送达时间',
  `complete_time` DATETIME DEFAULT NULL COMMENT '完成时间',
  `cancel_time` DATETIME DEFAULT NULL COMMENT '取消时间',
  `cancel_reason` VARCHAR(200) DEFAULT NULL COMMENT '取消原因',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_shop_id` (`shop_id`),
  KEY `idx_delivery_id` (`delivery_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';
```

#### 4.2.5 订单明细表（order_item）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| order_id | BIGINT | 否 | - | 订单ID |
| dish_id | BIGINT | 否 | - | 菜品ID |
| dish_name | VARCHAR(100) | 否 | - | 菜品名称 |
| dish_image | VARCHAR(255) | 是 | NULL | 菜品图片 |
| price | DECIMAL(10,2) | 否 | - | 单价 |
| quantity | INT | 否 | 1 | 数量 |
| subtotal | DECIMAL(10,2) | 否 | - | 小计 |

**建表语句：**

```sql
CREATE TABLE `order_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` BIGINT NOT NULL COMMENT '订单ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `dish_image` VARCHAR(255) DEFAULT NULL COMMENT '菜品图片',
  `price` DECIMAL(10,2) NOT NULL COMMENT '单价',
  `quantity` INT NOT NULL DEFAULT '1' COMMENT '数量',
  `subtotal` DECIMAL(10,2) NOT NULL COMMENT '小计',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';
```

#### 4.2.6 配送员表（delivery）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| user_id | BIGINT | 否 | - | 用户ID |
| work_no | VARCHAR(50) | 是 | NULL | 工号 |
| id_card | VARCHAR(20) | 是 | NULL | 身份证号 |
| delivery_count | INT | 否 | 0 | 配送数量 |
| rating | DECIMAL(2,1) | 否 | 5.0 | 评分 |
| status | INT | 否 | 1 | 状态（0-休息，1-工作） |

**建表语句：**

```sql
CREATE TABLE `delivery` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `work_no` VARCHAR(50) DEFAULT NULL COMMENT '工号',
  `id_card` VARCHAR(20) DEFAULT NULL COMMENT '身份证号',
  `delivery_count` INT NOT NULL DEFAULT '0' COMMENT '配送数量',
  `rating` DECIMAL(2,1) NOT NULL DEFAULT '5.0' COMMENT '评分',
  `status` INT NOT NULL DEFAULT '1' COMMENT '状态',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配送员表';
```

#### 4.2.7 评价表（comment）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| order_id | BIGINT | 否 | - | 订单ID |
| user_id | BIGINT | 否 | - | 用户ID |
| target_id | BIGINT | 否 | - | 目标ID（店铺/配送员） |
| target_type | INT | 否 | - | 目标类型（1-店铺，2-配送员） |
| rating | INT | 否 | 5 | 评分（1-5） |
| content | VARCHAR(500) | 是 | NULL | 评价内容 |
| reply | VARCHAR(500) | 是 | NULL | 回复内容 |
| reply_time | DATETIME | 是 | NULL | 回复时间 |
| is_anonymous | INT | 否 | 0 | 是否匿名 |
| create_time | DATETIME | 否 | CURRENT_TIMESTAMP | 创建时间 |

**建表语句：**

```sql
CREATE TABLE `comment` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` BIGINT NOT NULL COMMENT '订单ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `target_id` BIGINT NOT NULL COMMENT '目标ID',
  `target_type` INT NOT NULL COMMENT '目标类型',
  `rating` INT NOT NULL DEFAULT '5' COMMENT '评分',
  `content` VARCHAR(500) DEFAULT NULL COMMENT '评价内容',
  `reply` VARCHAR(500) DEFAULT NULL COMMENT '回复内容',
  `reply_time` DATETIME DEFAULT NULL COMMENT '回复时间',
  `is_anonymous` INT NOT NULL DEFAULT '0' COMMENT '是否匿名',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_target_id` (`target_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评价表';
```

#### 4.2.8 留言表（message）

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|--------|----------|----------|--------|------|
| id | BIGINT | 否 | 自增 | 主键ID |
| user_id | BIGINT | 否 | - | 用户ID |
| shop_id | BIGINT | 是 | NULL | 店铺ID |
| title | VARCHAR(100) | 否 | - | 标题 |
| content | VARCHAR(1000) | 否 | - | 内容 |
| reply | VARCHAR(1000) | 是 | NULL | 回复 |
| reply_time | DATETIME | 是 | NULL | 回复时间 |
| status | INT | 否 | 0 | 状态（0-未处理，1-已处理） |
| create_time | DATETIME | 否 | CURRENT_TIMESTAMP | 创建时间 |

**建表语句：**

```sql
CREATE TABLE `message` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `shop_id` BIGINT DEFAULT NULL COMMENT '店铺ID',
  `title` VARCHAR(100) NOT NULL COMMENT '标题',
  `content` VARCHAR(1000) NOT NULL COMMENT '内容',
  `reply` VARCHAR(1000) DEFAULT NULL COMMENT '回复',
  `reply_time` DATETIME DEFAULT NULL COMMENT '回复时间',
  `status` INT NOT NULL DEFAULT '0' COMMENT '状态',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_shop_id` (`shop_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='留言表';
```

### 4.3 数据库关系图

```
┌─────────────┐       ┌─────────────┐       ┌─────────────┐
│    user     │       │    shop     │       │    dish     │
├─────────────┤       ├─────────────┤       ├─────────────┤
│ id (PK)     │◄──────│ user_id(FK) │       │ shop_id(FK) │──────►
│ username    │       │ id (PK)     │◄──────│ id (PK)     │
│ password    │       │ shop_name   │       │ dish_name   │
│ role        │       │ rating      │       │ price       │
│ real_name   │       │ status      │       │ stock       │
└─────────────┘       └─────────────┘       └─────────────┘
      │                     │                     │
      │                     │                     │
      ▼                     ▼                     ▼
┌─────────────┐       ┌─────────────┐       ┌─────────────┐
│  delivery   │       │    order    │       │ order_item  │
├─────────────┤       ├─────────────┤       ├─────────────┤
│ user_id(FK) │       │ user_id(FK) │       │ order_id(FK)│
│ id (PK)     │       │ shop_id(FK) │       │ dish_id(FK) │
│ work_no     │       │ delivery_id │       │ price       │
│ rating      │       │ order_no    │       │ quantity    │
└─────────────┘       │ status      │       │ subtotal    │
                      └─────────────┘       └─────────────┘
                            │
                            ▼
                      ┌─────────────┐       ┌─────────────┐
                      │   comment   │       │   message   │
                      ├─────────────┤       ├─────────────┤
                      │ order_id(FK)│       │ user_id(FK) │
                      │ user_id(FK) │       │ shop_id(FK) │
                      │ target_id   │       │ title       │
                      │ rating      │       │ content     │
                      │ content     │       │ reply       │
                      └─────────────┘       └─────────────┘
```

### 4.4 索引设计

| 表名 | 索引名 | 索引类型 | 字段 | 说明 |
|------|--------|----------|------|------|
| user | uk_username | 唯一索引 | username | 保证用户名唯一 |
| shop | idx_user_id | 普通索引 | user_id | 加速按用户查询 |
| dish | idx_shop_id | 普通索引 | shop_id | 加速按店铺查询 |
| order | uk_order_no | 唯一索引 | order_no | 保证订单号唯一 |
| order | idx_user_id | 普通索引 | user_id | 加速按用户查询 |
| order | idx_shop_id | 普通索引 | shop_id | 加速按店铺查询 |
| order | idx_status | 普通索引 | status | 加速按状态查询 |
| order_item | idx_order_id | 普通索引 | order_id | 加速按订单查询 |
| comment | idx_target_id | 普通索引 | target_id | 加速按目标查询 |
| message | idx_user_id | 普通索引 | user_id | 加速按用户查询 |

### 4.5 数据字典

#### 4.5.1 用户状态字典

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 0 | 待审核 | 新注册用户，等待管理员审核 |
| 1 | 已审核 | 审核通过，可以正常使用系统 |
| 2 | 已拒绝 | 审核被拒绝，无法使用系统 |

#### 4.5.2 用户角色字典

| 角色值 | 角色名称 | 权限说明 |
|--------|----------|----------|
| student | 学生用户 | 浏览店铺、下单、评价等 |
| shop | 商家用户 | 管理店铺、菜品、处理订单 |
| delivery | 配送员 | 接单配送、查看配送记录 |
| admin | 管理员 | 用户审核、系统管理 |

#### 4.5.3 订单状态字典

| 状态值 | 状态名称 | 说明 | 可执行操作 |
|--------|----------|------|------------|
| 0 | 待支付 | 订单已创建，等待支付 | 取消订单、支付 |
| 1 | 待接单 | 已支付，等待商家接单 | 商家接单/拒绝 |
| 2 | 待配送 | 商家已接单，等待配送员 | 配送员接单 |
| 3 | 配送中 | 配送员已接单，正在配送 | 确认送达 |
| 4 | 已送达 | 已送达目的地 | 用户确认收货 |
| 5 | 已完成 | 用户已确认收货 | 评价订单 |
| 6 | 已取消 | 订单已取消 | 无 |

#### 4.5.4 店铺状态字典

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 0 | 休息中 | 店铺暂停营业，不显示在列表中 |
| 1 | 营业中 | 店铺正常营业，可接受订单 |

#### 4.5.5 菜品状态字典

| 状态值 | 状态名称 | 说明 |
|--------|----------|------|
| 0 | 已下架 | 菜品已下架，不显示在店铺页面 |
| 1 | 已上架 | 菜品正常销售 |

### 4.6 数据库关系详细说明

#### 4.6.1 用户与店铺关系

- **关系类型**：一对一（1:1）
- **说明**：一个商家用户只能拥有一个店铺
- **外键**：shop.user_id 关联 user.id
- **约束**：删除用户时需先删除对应店铺

#### 4.6.2 店铺与菜品关系

- **关系类型**：一对多（1:N）
- **说明**：一个店铺可以有多个菜品
- **外键**：dish.shop_id 关联 shop.id
- **约束**：删除店铺时需先删除所有菜品

#### 4.6.3 用户与订单关系

- **关系类型**：一对多（1:N）
- **说明**：一个用户可以创建多个订单
- **外键**：order.user_id 关联 user.id
- **约束**：删除用户时需检查是否有未完成订单

#### 4.6.4 订单与订单明细关系

- **关系类型**：一对多（1:N）
- **说明**：一个订单可以包含多个菜品明细
- **外键**：order_item.order_id 关联 order.id
- **约束**：删除订单时级联删除订单明细

#### 4.6.5 订单与配送员关系

- **关系类型**：多对一（N:1）
- **说明**：多个订单可以由同一个配送员配送
- **外键**：order.delivery_id 关联 delivery.id
- **约束**：可为空，表示尚未分配配送员

### 4.7 数据库初始化脚本

#### 4.7.1 创建数据库

```sql
CREATE DATABASE IF NOT EXISTS campus_takeout 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_general_ci;

USE campus_takeout;
```

#### 4.7.2 初始化管理员账号

```sql
INSERT INTO user (username, password, role, real_name, phone, email, status) 
VALUES ('admin', '$2a$10$...', 'admin', '系统管理员', '13800000000', 'admin@campus.edu', 1);
```

#### 4.7.3 初始化测试数据

```sql
INSERT INTO user (username, password, role, real_name, phone, status) VALUES
('student1', '$2a$10$...', 'student', '张三', '13800000001', 1),
('shop1', '$2a$10$...', 'shop', '李四', '13800000002', 1),
('delivery1', '$2a$10$...', 'delivery', '王五', '13800000003', 1);

INSERT INTO shop (user_id, shop_name, shop_desc, shop_address, shop_phone, rating, status) VALUES
(2, '美味餐厅', '提供各种美食', '校园东门', '13800000002', 4.8, 1);

INSERT INTO dish (shop_id, dish_name, dish_desc, price, stock, status) VALUES
(1, '红烧肉', '经典红烧肉', 25.00, 100, 1),
(1, '宫保鸡丁', '正宗川菜', 22.00, 100, 1),
(1, '鱼香肉丝', '下饭神器', 20.00, 100, 1);
```

### 4.8 数据库备份与恢复

#### 4.8.1 备份策略

- **全量备份**：每天凌晨2点执行一次全量备份
- **增量备份**：每4小时执行一次增量备份
- **备份保留**：全量备份保留30天，增量备份保留7天

#### 4.8.2 备份命令

```bash
mysqldump -u root -p campus_takeout > backup_$(date +%Y%m%d).sql
```

#### 4.8.3 恢复命令

```bash
mysql -u root -p campus_takeout < backup_20260304.sql
```

---

## 5 用户界面设计

### 5.1 界面设计原则

1. **一致性**：整个系统的界面风格保持一致，包括颜色、字体、按钮样式等
2. **简洁性**：界面设计简洁明了，避免过多的装饰元素
3. **易用性**：操作流程简单直观，用户能快速完成操作
4. **响应式**：界面能适应不同屏幕尺寸
5. **可访问性**：界面元素清晰可见，便于用户识别和操作

### 5.2 界面风格

- **主色调**：蓝色系（#4a90e2）
- **辅助色**：灰色系（#666、#999）
- **背景色**：浅灰色（#f5f7fa）
- **字体**：Microsoft YaHei、Arial
- **圆角**：按钮和卡片使用圆角设计

### 5.3 页面结构设计

#### 5.3.1 登录页面

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│                        顶部Logo区域                          │
│                    校园外卖系统                               │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│                    ┌─────────────────┐                      │
│                    │   用户名输入框   │                      │
│                    └─────────────────┘                      │
│                    ┌─────────────────┐                      │
│                    │   密码输入框     │                      │
│                    └─────────────────┘                      │
│                    ┌─────────────────┐                      │
│                    │    登录按钮      │                      │
│                    └─────────────────┘                      │
│                    ┌─────────────────┐                      │
│                    │   注册链接       │                      │
│                    └─────────────────┘                      │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 居中布局，突出登录表单
- 输入框带有图标提示
- 登录按钮醒目突出

#### 5.3.2 学生端首页

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│  Logo    │  首页  │  我的订单  │  购物车  │    用户信息     │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                    搜索框                            │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                             │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │  店铺1   │  │  店铺2   │  │  店铺3   │  │  店铺4   │   │
│  │  图片    │  │  图片    │  │  图片    │  │  图片    │   │
│  │  名称    │  │  名称    │  │  名称    │  │  名称    │   │
│  │  评分    │  │  评分    │  │  评分    │  │  评分    │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│                                                             │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │  店铺5   │  │  店铺6   │  │  店铺7   │  │  店铺8   │   │
│  │  图片    │  │  图片    │  │  图片    │  │  图片    │   │
│  │  名称    │  │  名称    │  │  名称    │  │  名称    │   │
│  │  评分    │  │  评分    │  │  评分    │  │  评分    │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 顶部导航栏固定
- 搜索框突出显示
- 店铺卡片网格布局
- 显示店铺图片、名称、评分

#### 5.3.3 店铺详情页面

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│                        导航栏                                │
├─────────────────────────────────────────────────────────────┤
│  ┌───────────────────────────────────────────────────────┐ │
│  │  店铺图片  │  店铺名称                                 │ │
│  │           │  店铺描述                                 │ │
│  │           │  评分 │ 月销量 │ 营业时间                 │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  菜品分类标签                                          │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  菜品图片  │  菜品名称  │  价格  │  销量  │  加入购物车│ │
│  ├───────────────────────────────────────────────────────┤ │
│  │  菜品图片  │  菜品名称  │  价格  │  销量  │  加入购物车│ │
│  ├───────────────────────────────────────────────────────┤ │
│  │  菜品图片  │  菜品名称  │  价格  │  销量  │  加入购物车│ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  用户评价                                              │ │
│  └───────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────┤
│                    购物车浮层                                │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 店铺信息区域突出
- 菜品列表清晰展示
- 购物车浮层方便操作
- 用户评价区域展示

#### 5.3.4 订单列表页面

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│                        导航栏                                │
├─────────────────────────────────────────────────────────────┤
│  ┌───────────────────────────────────────────────────────┐ │
│  │  全部 │ 待支付 │ 待接单 │ 配送中 │ 已完成              │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  订单编号：ORD12345678                                 │ │
│  │  ─────────────────────────────────────────────────────│ │
│  │  店铺名称                                              │ │
│  │  菜品1 x 1          ¥10.00                            │ │
│  │  菜品2 x 2          ¥20.00                            │ │
│  │  ─────────────────────────────────────────────────────│ │
│  │  共3件商品  实付¥32.00    状态：待支付    [去支付]    │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  订单编号：ORD12345679                                 │ │
│  │  ...                                                   │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 状态筛选标签页
- 订单卡片清晰展示
- 操作按钮根据状态显示

#### 5.3.5 商家端首页

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│  Logo    │  首页  │  菜品管理  │  订单管理  │  评价  │ 用户  │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │  今日订单   │  │  今日收入   │  │  待处理     │         │
│  │    12       │  │  ¥358.00    │  │    3        │         │
│  └─────────────┘  └─────────────┘  └─────────────┘         │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  待处理订单                                            │ │
│  ├───────────────────────────────────────────────────────┤ │
│  │  订单号    │  用户    │  金额  │  时间  │  操作       │ │
│  │  ORD001   │  张三    │  ¥35  │ 12:30 │ [接单][拒绝]│ │
│  │  ORD002   │  李四    │  ¥28  │ 12:25 │ [接单][拒绝]│ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 数据统计卡片
- 待处理订单列表
- 快捷操作按钮

#### 5.3.6 配送员端首页

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│  Logo    │  首页  │  待接单  │  配送记录  │    用户信息     │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │  今日配送   │  │  配送中     │  │  总配送     │         │
│  │    8        │  │    2        │  │    156      │         │
│  └─────────────┘  └─────────────┘  └─────────────┘         │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  待配送订单                                            │ │
│  ├───────────────────────────────────────────────────────┤ │
│  │  订单号    │  商家    │  地址    │  金额  │  操作     │ │
│  │  ORD001   │  店铺A   │  地址1  │  ¥35  │ [接单]    │ │
│  │  ORD002   │  店铺B   │  地址2  │  ¥28  │ [接单]    │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 配送统计卡片
- 待接单订单列表
- 接单操作按钮

#### 5.3.7 管理员端首页

**页面布局：**
```
┌─────────────────────────────────────────────────────────────┐
│  Logo    │  首页  │  用户管理  │  订单管理  │  留言管理     │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │  用户总数   │  │  商家数量   │  │  今日订单   │         │
│  │    156      │  │    12       │  │    45       │         │
│  └─────────────┘  └─────────────┘  └─────────────┘         │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │  待审核用户                                            │ │
│  ├───────────────────────────────────────────────────────┤ │
│  │  用户名    │  姓名    │  角色    │  时间  │  操作     │ │
│  │  user1    │  张三    │  学生   │ 10:30 │ [通过][拒绝]│ │
│  │  user2    │  李四    │  商家   │ 09:25 │ [通过][拒绝]│ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

**设计要点：**
- 数据统计卡片
- 待审核用户列表
- 审核操作按钮

### 5.4 交互设计

#### 5.4.1 表单交互

- 输入框获得焦点时显示边框高亮
- 输入验证失败时显示红色边框和错误提示
- 提交按钮点击后显示加载状态
- 操作成功/失败显示提示消息

#### 5.4.2 列表交互

- 列表项悬停时显示背景色变化
- 操作按钮悬停时显示提示文字
- 删除操作需要二次确认
- 列表支持分页加载

#### 5.4.3 状态反馈

- 订单状态变化时显示状态标签
- 操作按钮根据状态显示/隐藏
- 加载中显示进度指示器
- 错误信息友好提示

---

## 6 接口设计

### 6.1 用户认证接口

| 接口路径 | 请求方法 | 功能描述 |
|----------|----------|----------|
| /login | GET | 显示登录页面 |
| /login | POST | 用户登录 |
| /register | GET | 显示注册页面 |
| /register | POST | 用户注册 |
| /logout | GET | 用户登出 |

### 6.2 学生端接口

| 接口路径 | 请求方法 | 功能描述 |
|----------|----------|----------|
| /student | GET | 学生首页 |
| /student/shop/{id} | GET | 店铺详情 |
| /student/search | GET | 搜索菜品 |
| /student/cart/add | POST | 添加购物车 |
| /student/cart | GET | 购物车页面 |
| /student/order/create | POST | 创建订单 |
| /student/orders | GET | 订单列表 |
| /student/order/pay/{id} | POST | 支付订单 |
| /student/order/cancel/{id} | POST | 取消订单 |
| /student/order/confirm/{id} | POST | 确认收货 |
| /student/comment | POST | 提交评价 |

### 6.3 商家端接口

| 接口路径 | 请求方法 | 功能描述 |
|----------|----------|----------|
| /shop | GET | 商家首页 |
| /shop/dishes | GET | 菜品列表 |
| /shop/dish/add | POST | 添加菜品 |
| /shop/dish/update | POST | 更新菜品 |
| /shop/dish/delete/{id} | POST | 删除菜品 |
| /shop/orders | GET | 订单列表 |
| /shop/order/accept/{id} | POST | 接单 |
| /shop/order/reject/{id} | POST | 拒绝订单 |
| /shop/comments | GET | 评价列表 |
| /shop/messages | GET | 留言列表 |

### 6.4 配送员端接口

| 接口路径 | 请求方法 | 功能描述 |
|----------|----------|----------|
| /delivery | GET | 配送员首页 |
| /delivery/orders | GET | 待接单列表 |
| /delivery/accept/{id} | POST | 接单 |
| /delivery/records | GET | 配送记录 |
| /delivery/arrive/{id} | POST | 确认送达 |
| /delivery/complete/{id} | POST | 完成配送 |

### 6.5 管理员端接口

| 接口路径 | 请求方法 | 功能描述 |
|----------|----------|----------|
| /admin | GET | 管理员首页 |
| /admin/users | GET | 用户列表 |
| /admin/user/approve/{id} | POST | 审核通过 |
| /admin/user/reject/{id} | POST | 审核拒绝 |
| /admin/user/delete/{id} | POST | 删除用户 |
| /admin/orders | GET | 订单列表 |
| /admin/order/{id} | GET | 订单详情 |
| /admin/messages | GET | 留言列表 |
| /admin/message/reply/{id} | POST | 回复留言 |
| /admin/message/delete/{id} | POST | 删除留言 |

---

## 7 安全设计

### 7.1 认证与授权

- 使用Session进行用户认证
- 密码使用BCrypt算法加密存储
- 基于角色的访问控制（RBAC）
- 登录状态检查拦截器

### 7.2 数据安全

- 敏感数据加密存储
- 数据库连接使用SSL
- 防止SQL注入（使用MyBatis参数化查询）
- 防止XSS攻击（Thymeleaf自动转义）

### 7.3 网络安全

- Cookie设置HttpOnly属性
- Session超时自动退出
- 防止CSRF攻击

---

## 8 部署设计

### 8.1 运行环境

| 环境 | 配置要求 |
|------|----------|
| 操作系统 | Windows/Linux/MacOS |
| JDK版本 | JDK 8及以上 |
| 数据库 | MySQL 8.0 |
| 内存 | 最低2GB，推荐4GB |
| 磁盘 | 最低1GB可用空间 |

### 8.2 部署步骤

1. 安装JDK环境
2. 安装MySQL数据库
3. 创建数据库并导入SQL脚本
4. 修改application.yml配置文件
5. 运行mvn spring-boot:run启动应用
6. 访问http://localhost:8080

### 8.3 配置说明

主要配置项：

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_takeout
    username: root
    password: your_password
```

---

## 附录

### 附录A：系统截图

（此处可添加系统各页面截图）

### 附录B：测试用例

（此处可添加测试用例列表）

### 附录C：修订历史

| 版本 | 日期 | 修订人 | 修订内容 |
|------|------|--------|----------|
| 1.0 | 2026-03-04 | 开发团队 | 初始版本 |

---

**文档结束**
