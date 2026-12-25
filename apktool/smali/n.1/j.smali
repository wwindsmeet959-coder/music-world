.class public final Ln/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LJ/j0;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LP0/j;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LP0/j;-><init>(J)V

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ln/j;->a:LJ/j0;

    return-void
.end method
