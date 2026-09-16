# Quran-Grammar-Dictionary

This project is based on https://corpus.quran.com/. A simple app with Verb Conjugation, Lanes Lexicon, Hans Dictionary, Simple Adjectival (صفة) & Possessive Phrases (إضافَة). Implemented Accusative (ان واخواتها), Conditional Phrases, and verb kana only from Surah 1 to 8 & 59 to 114; an ongoing project.

I had manually marked the phrases' string indexes, so there would be errors here and there; it is an ongoing project, still proofreading and debugging.

Incorporated Hans and Lanes Dictionary (around 100 words), which are still being updated in both.

Incorporated Verb Conjugation based on the Sarf - Arabic Morphology System at https://sourceforge.net/projects/sarf/, a comprehensive software. I have just adapted it for Android, keeping the logic as is except for the Noun of time and place, and have not implemented the Gerunds. Converted the XML data file into the SQLite db "v3-conjugator.db".

Well, I am not a professional programmer, so please be easy on me regarding the lack of documentation or comments; I did everything on the fly, so to speak.

Lanes Lexicon from https://github.com/laneslexicon/LexiconDatabase/releases
