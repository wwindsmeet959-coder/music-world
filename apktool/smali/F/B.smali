.class public abstract LF/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;

.field public static final b:LF/h;

.field public static final c:LF/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LF/A;->e:LF/A;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LF/B;->a:LJ/Y0;

    new-instance v0, LF/h;

    const v1, 0x3e23d70a    # 0.16f

    const v2, 0x3e75c28f    # 0.24f

    const v3, 0x3da3d70a    # 0.08f

    invoke-direct {v0, v1, v2, v3, v2}, LF/h;-><init>(FFFF)V

    sput-object v0, LF/B;->b:LF/h;

    new-instance v0, LF/h;

    const v1, 0x3df5c28f    # 0.12f

    const v2, 0x3d23d70a    # 0.04f

    invoke-direct {v0, v3, v1, v2, v1}, LF/h;-><init>(FFFF)V

    sput-object v0, LF/B;->c:LF/h;

    return-void
.end method
