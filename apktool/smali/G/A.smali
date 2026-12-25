.class public abstract LG/A;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LF/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LF/h;

    const v1, 0x3da3d70a    # 0.08f

    const v2, 0x3dcccccd    # 0.1f

    const v3, 0x3e23d70a    # 0.16f

    invoke-direct {v0, v3, v2, v1, v2}, LF/h;-><init>(FFFF)V

    sput-object v0, LG/A;->a:LF/h;

    return-void
.end method
