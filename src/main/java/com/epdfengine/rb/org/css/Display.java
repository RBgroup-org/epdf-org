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

/** The CSS {@code display} values the layout engine dispatches on. */
public enum Display {
    BLOCK,
    INLINE,
    INLINE_BLOCK,
    FLEX,
    GRID,
    TABLE,
    TABLE_ROW_GROUP,
    TABLE_ROW,
    TABLE_CELL,
    LIST_ITEM,
    NONE
}
