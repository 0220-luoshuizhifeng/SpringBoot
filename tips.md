xxxMapper上要加@Mapper，下面才注入@select之类的和“public abstract 等方法”——接口里的方法默认就是 public abstract，
不用写也写不出方法体；写 List<Student> findAll(); 这一行就够；
然后写个javabean，javabean 放到 entity 包里，
xxxController上注入@RestController，
构造mybatis，“构造 mybatis”——准确说是 “在 Controller 的构造器里注入 Mapper”，MyBatis 和 Spring 在后台替你把这个接口变成可用对象，你不用自己 new；
下面就看是什么类型，用Get还是Post，
值是怎么得到的:@PathVariable、@RequeParam、@RequestBody