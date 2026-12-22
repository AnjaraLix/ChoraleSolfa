package com.anjaramamy.choralesolfa.model

/** The seven scale degrees of tonic sol-fa: d r m f s l t. */
enum class Syllable { D, R, M, F, S, L, T }

/**
 * Chromatic alteration: consonant + "i" = sharp, consonant + "a" = flat.
 * Valid combinations per note — d:di  r:ri/ra  m:ma  f:fi  s:si  l:li/la  t:ta.
 */
enum class Alteration { NATURAL, SHARP, FLAT }
