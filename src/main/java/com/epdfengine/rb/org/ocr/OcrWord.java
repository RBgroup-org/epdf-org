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
package com.epdfengine.rb.org.ocr;

/**
 * One recognised word and its bounding box, in <b>image pixels</b> with the origin at the
 * top-left (the coordinate system OCR engines use). {@link SearchableText} maps it to PDF space.
 */
public record OcrWord(String text, double x, double y, double width, double height) {}
