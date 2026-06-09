package com.homeai.interior_ai.ai;

import java.util.List;

public interface AIClient {
    List<String> generate(String imageUrl, String prompt, int count);
}
