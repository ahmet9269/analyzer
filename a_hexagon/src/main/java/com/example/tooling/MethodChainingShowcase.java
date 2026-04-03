package com.example.tooling;

public class MethodChainingShowcase {

  public static class QueryBuilder {
    private String table;
    private String condition;
    private String orderBy;
    private int limit;
    private int offset;

    public QueryBuilder from(String table) {
      this.table = table;
      return this;
    }

    public QueryBuilder where(String condition) {
      this.condition = condition;
      return this;
    }

    public QueryBuilder orderBy(String column) {
      this.orderBy = column;
      return this;
    }

    public QueryBuilder limit(int limit) {
      this.limit = limit;
      return this;
    }

    public QueryBuilder offset(int offset) {
      this.offset = offset;
      return this;
    }

    public String build() {
      return "SELECT * FROM "
          + table
          + " WHERE "
          + condition
          + " ORDER BY "
          + orderBy
          + " LIMIT "
          + limit
          + " OFFSET "
          + offset;
    }
  }

  public static void main(String[] args) {
    // nesne.method().method2().method3() örneği
    QueryBuilder query =
        new QueryBuilder().from("users").where("age > 18").orderBy("created_at").limit(10).limit(0);

    System.out.println(query);
  }
}

