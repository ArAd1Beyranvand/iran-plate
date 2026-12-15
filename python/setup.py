"""Copies the images these plates paint (kept once, in ../flutter/assets) into the package before it is built."""
import shutil
from pathlib import Path

from setuptools import setup

assets = Path(__file__).parent.parent / "flutter" / "assets"
if assets.is_dir():
    shutil.copytree(assets, Path(__file__).parent / "iran_plate" / "assets", dirs_exist_ok=True)
setup()
