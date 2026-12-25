.class public final LJ/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/A0;


# instance fields
.field public final d:LJ/n;


# direct methods
.method public constructor <init>(LJ/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ/m;->d:LJ/n;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, LJ/m;->d:LJ/n;

    invoke-virtual {v0}, LJ/n;->p()V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, LJ/m;->d:LJ/n;

    invoke-virtual {v0}, LJ/n;->p()V

    return-void
.end method
