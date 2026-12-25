.class public abstract LF/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lo/m0;

    sget-object v1, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    const/4 v2, 0x0

    const/16 v3, 0xf

    invoke-direct {v0, v3, v2, v1}, Lo/m0;-><init>(IILo/x;)V

    sput-object v0, LF/w;->a:Lo/m0;

    return-void
.end method
