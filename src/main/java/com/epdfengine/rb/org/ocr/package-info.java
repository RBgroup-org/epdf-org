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
/**
 * OCR: epdf-org owns the imaging pipeline (binarize, deskew, denoise, segment) and
 * the invisible text-layer writer. The recognizer is supplied through the
 * {@code spi.OcrProvider} port (no bundled model).
 */
package com.epdfengine.rb.org.ocr;
