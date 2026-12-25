.class public abstract LI/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD0/J;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v13, LO0/e;

    sget v0, LO0/d;->a:F

    const/4 v1, 0x0

    invoke-direct {v13, v0, v1}, LO0/e;-><init>(FI)V

    sget-object v0, LD0/J;->d:LD0/J;

    sget-object v12, LH/c;->a:LD0/w;

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const v14, 0xe7ffff

    invoke-static/range {v0 .. v14}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v0

    sput-object v0, LI/l;->a:LD0/J;

    return-void
.end method
