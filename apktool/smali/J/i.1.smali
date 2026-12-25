.class public abstract LJ/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR/a;

.field public static final b:LR/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LJ/h;->f:LJ/h;

    new-instance v1, LR/a;

    const v2, 0x38ea4dba

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v0}, LR/a;-><init>(IZLq2/e;)V

    sput-object v1, LJ/i;->a:LR/a;

    sget-object v0, LJ/h;->g:LJ/h;

    new-instance v1, LR/a;

    const v2, 0x72535ae8

    invoke-direct {v1, v2, v3, v0}, LR/a;-><init>(IZLq2/e;)V

    sput-object v1, LJ/i;->b:LR/a;

    return-void
.end method
