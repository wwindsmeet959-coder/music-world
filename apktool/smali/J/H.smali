.class public final LJ/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/A0;


# instance fields
.field public final d:LD2/c;

.field public e:LJ/I;


# direct methods
.method public constructor <init>(LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ/H;->d:LD2/c;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    sget-object v0, LJ/d;->h:LJ/J;

    iget-object v1, p0, LJ/H;->d:LD2/c;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/I;

    iput-object v0, p0, LJ/H;->e:LJ/I;

    return-void
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, LJ/H;->e:LJ/I;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LJ/I;->a()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJ/H;->e:LJ/I;

    return-void
.end method
