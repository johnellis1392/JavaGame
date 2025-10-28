# OBJ File Format

[Wikipedia Page](https://en.wikipedia.org/wiki/Wavefront_.obj_file)

## Types of Data


### Vertex Data:
Vertex in 3D space.
(x, y, z, [w])
`v 0.123 0.234 0.345 1.0`
w is optional and defaults to 1.0


### Parameter Space Vertices:
Define points in a parameter space of a curve or a surface.

(u, [v, w])
`vp 0.31 0.21 2.1`


### Face Elements
Definitions of collections of vertices which make faces.

Vertex indices:
`f v1 v2 v3`

Vertex texture coordinates indices:
`f v1/vt1 v2/vt2 v3/vt3`

Vertex normal indices:
`f v1/vt1/vn1 v2/vt2/vn2 v3/vt3/vn3`

Vertex normals without textures:
`f v1//vn1 v2//vn2 v3//vn3`


### Line Elements:
Vertex indices which build a polyline.
`l 5 8 1 2 4 9`


### Vertex Texture Data:
(u, [v, w])
`vt 0.500 1 [0]`


### Vertex Normals:
(x, y, z)
`vn 0.707 0.000 0.707`


### Polygonal Face Element:
`f 1 2 3`
or
`f 6/4/1 3/5/3 7/6/5`


### Named Objects
`o [object name]`


### Named Group
`g [group name]`


### Smooth Shading
Enable smooth shading.
`s 1`

Disable smooth shading.
`s off`

