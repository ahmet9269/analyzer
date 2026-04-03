package com.example.tooling;

import java.util.*;

public class LintIssueShowcase {

  public String classify(int value) {
    List<String> labels = new ArrayList<>();
    if (value > 10) labels.add("large");
    if (value > 5) {
      labels.add("medium");
    }
    labels.add("checked");

    return labels.isEmpty()
        ? "small"
        : "This line is intentionally longer than one hundred characters so that Checkstyle can report a line length violation immediately: "
            + labels.get(0);
  }
}

