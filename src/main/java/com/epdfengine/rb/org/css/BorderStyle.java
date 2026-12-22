/*
 * ePDF Engine (epdf-org) — an open-source PDF engine and toolkit.
 * Part of the ePDF Engine project.  Copyright (c) 2026 Rupesh Borse.
 *
 * Licensed under the Apache License, Version 2.0. See LICENSE at the
 * repository root for the full terms.
 *
 * SPDX-License-Identifier: Apache-2.0
 *
 * Original clean-room work: no third-party or copyleft (AGPL/GPL) code.
 * Cryptography is intentionally out of scope for epdf-org.
 *
 * Author: Rupesh Borse
 */
package com.epdfengine.rb.org.css;

import java.util.Locale;

/** The CSS {@code border-style} values the painter can stroke. */
public enum BorderStyle {
    SOLID, DASHED, DOTTED, NONE;

    public static BorderStyle parse(String v) {
        if (v == null) return SOLID;
        return switch (v.trim().toLowerCase(Locale.ROOT)) {
            case "dashed" -> DASHED;
            case "dotted" -> DOTTED;
            case "none", "hidden" -> NONE;
            default -> SOLID;
        };
    }
}
