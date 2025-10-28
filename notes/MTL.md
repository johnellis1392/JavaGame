# Material File Format

[Wikipedia Page](https://en.wikipedia.org/wiki/Wavefront_.obj_file)

Multiple materials can be defined in the same file.

## Types of Data

### newmtl
Statement to define a new material.
`newmtl Colored`


### Ambient Color
Defined using RGB
`Ka 1.000 1.000 1.000`


### Diffuse Color
Also defined using RGB
`Kd 1.000 1.000 1.000`


### Specular Color
Specular Color:
`Ks 0.0 0.0 0.0`

Specular Exponent (ranges between 0 and 1000):
`Ns 10.000`


### Transparency
Either use d:
`d 0.9`

Or Tr, which is defined as `Tr = 1 - d`:
`Tr 0.1`


### Transmission Filter Color
Using RGB:
`Tf 1.0 0.5 0.5`

Using CIEXYZ (y and z are optional, default to x if excluded):
`Tf xyz 1.0 0.5 0.5`

`Tf spectral <filename>.rfl <optional factor>`


### Optical Density
Optical density or index of refraction:
`Ni 1.45000`


### Illumination Models

There are multiple illumination models available:
- 0: Color on and Ambient off
- 1: Color on and ambient on
- 2: Highlight on
- 3: Reflection on and Ray trace on
- 4: Transparency: Glass on, Reflection: Ray trace on
- 5: Reflection: Fresnel on and Ray trace on
- 6: Transparency: Refraction on, Reflection: Fresnel off and Ray Trace on
- 7: Transparency: Refraction on, Reflection: Fresnel on and Ray Trace on
- 8: Reflection on and Ray Trace off
- 9: Transparency: Glass on, Reflection: Ray Trace off
- 10: Casts shadows onto invisible surfaces

Example:
`illum 2`


