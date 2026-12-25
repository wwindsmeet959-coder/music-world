.class public final LL0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/G;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LA/G;

    const/16 v1, 0xb

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LA/G;-><init>(IZ)V

    invoke-static {}, Lm1/h;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LA/G;->l()LJ/X0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, LA/G;->e:Ljava/lang/Object;

    sput-object v0, LL0/j;->a:LA/G;

    return-void
.end method
