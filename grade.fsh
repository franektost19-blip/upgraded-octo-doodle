#version 150
uniform sampler2D InSampler;
uniform float Sat, Vib, Con, Bri, TintStr, TintR, TintG, TintB;
in vec2 texCoord;
out vec4 fragColor;
float lum(vec3 c){ return dot(c, vec3(0.2126, 0.7152, 0.0722)); }
void main() {
    vec3 c = texture(InSampler, texCoord).rgb;
    float chroma = max(c.r, max(c.g, c.b)) - min(c.r, min(c.g, c.b));
    float k = Sat * (1.0 + Vib * (1.0 - chroma));      // vibrance: dull colours get more
    c = mix(vec3(lum(c)), c, max(k, 0.0));
    c = (c - 0.5) * Con + 0.5 + Bri;
    vec3 t = vec3(TintR, TintG, TintB);
    c = mix(c, t * (lum(c) / max(lum(t), 0.001)), TintStr); // tint keeps brightness
    fragColor = vec4(clamp(c, 0.0, 1.0), 1.0);
}
