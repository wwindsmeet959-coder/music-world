.class public final LG1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ1/h;


# instance fields
.field public final synthetic a:LG1/r;


# direct methods
.method public synthetic constructor <init>(LG1/r;)V
    .locals 0

    iput-object p1, p0, LG1/n;->a:LG1/r;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(LF1/i;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LG1/n;->a:LG1/r;

    iget-object v0, v0, LG1/r;->i:LT2/Q;

    new-instance v1, LG1/q;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LG1/q;-><init>(LT2/Q;I)V

    invoke-static {v1, p1}, LT2/F;->j(LT2/f;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
