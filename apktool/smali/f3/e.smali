.class public final Lf3/e;
.super Lf3/d;
.source "SourceFile"


# instance fields
.field public final c:Z


# direct methods
.method public constructor <init>(LN1/h;Z)V
    .locals 0

    invoke-direct {p0, p1}, Lf3/d;-><init>(LN1/h;)V

    iput-boolean p2, p0, Lf3/e;->c:Z

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lf3/e;->c:Z

    if-eqz v0, :cond_0

    invoke-super {p0, p1}, Lf3/d;->k(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lf3/d;->i(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
