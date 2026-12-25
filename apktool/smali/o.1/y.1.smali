.class public abstract Lo/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/u;

.field public static final b:Lo/u;

.field public static final c:Landroidx/media3/extractor/metadata/id3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lo/u;

    const v1, 0x3ecccccd    # 0.4f

    const/4 v2, 0x0

    const v3, 0x3e4ccccd    # 0.2f

    invoke-direct {v0, v1, v2, v3}, Lo/u;-><init>(FFF)V

    sput-object v0, Lo/y;->a:Lo/u;

    new-instance v0, Lo/u;

    invoke-direct {v0, v2, v2, v3}, Lo/u;-><init>(FFF)V

    sput-object v0, Lo/y;->b:Lo/u;

    new-instance v0, Lo/u;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3}, Lo/u;-><init>(FFF)V

    new-instance v0, Landroidx/media3/extractor/metadata/id3/a;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Landroidx/media3/extractor/metadata/id3/a;-><init>(I)V

    sput-object v0, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    return-void
.end method
