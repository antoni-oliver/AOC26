:- use_module(library(clpfd)).

solve(SHOVELx, SHOVELy) :- 
  Ax #= 10606, Ay #= 13707,
  Bx #= Ax + 17, By #= Ay + -161,
  Cx #= Dx + -91, Cy #= Dy + 60,
  Ex #= 10379, Ey #= 13888,
  Gx #= Hx + 0, Gy #= Hy + -0,
  SHOVELx #= Fx - (Fx - Cx) // 2, SHOVELy #= Fy - (Fy - Cy) // 2,
  2 * SHOVELx #= 2 * Fx - (Fx - Cx), 2 * SHOVELy #= 2 * Fy - (Fy - Cy),
  Fx #= 9960, Fy #= 13817,
  Dx #= Ex - (Ex - Bx) // 2, Dy #= Ey - (Ey - By) // 2,
  2 * Dx #= 2 * Ex - (Ex - Bx), 2 * Dy #= 2 * Ey - (Ey - By).
