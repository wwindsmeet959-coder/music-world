.class public final LI2/c;
.super LI2/a;
.source "SourceFile"


# instance fields
.field public final f:LI2/b;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, LI2/e;-><init>()V

    new-instance v0, LI2/b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LI2/b;-><init>(I)V

    iput-object v0, p0, LI2/c;->f:LI2/b;

    return-void
.end method


# virtual methods
.method public final c()Ljava/util/Random;
    .locals 2

    iget-object v0, p0, LI2/c;->f:LI2/b;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/util/Random;

    return-object v0
.end method
