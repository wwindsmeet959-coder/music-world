.class public final Ll0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll0/b;


# instance fields
.field public final a:LJ/j0;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ll0/a;

    invoke-direct {v0, p1}, Ll0/a;-><init>(I)V

    sget-object p1, LJ/W;->i:LJ/W;

    invoke-static {v0, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ll0/c;->a:LJ/j0;

    return-void
.end method
