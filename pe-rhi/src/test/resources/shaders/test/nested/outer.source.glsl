#version 999 core
#include "/shaders/test/nested/inner"
float outerValue() { return innerValue(); }
