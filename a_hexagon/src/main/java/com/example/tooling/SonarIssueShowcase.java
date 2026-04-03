package com.example.tooling;

import java.util.ArrayList;
import java.util.List;

public class SonarIssueShowcase {

  public int parseOrZero(String value) {
    try {
      return Integer.parseInt(value);
    } catch (Exception ex) {
      return 0;
    }
  }

  public String pickLabel(int level) {
    if (level > 10) {
      return "demo";
    }
    if (level > 5) {
      return "demo";
    }
    return "demo";
  }

  @SuppressWarnings({"rawtypes", "unchecked"})
  public List rawListUsage() {
    List values = new ArrayList();
    values.add("sample");
    return values;
  }
}

