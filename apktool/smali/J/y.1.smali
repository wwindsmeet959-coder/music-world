.class public final LJ/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/A0;


# instance fields
.field public final d:LV2/c;


# direct methods
.method public constructor <init>(LV2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ/y;->d:LV2/c;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final c()V
    .locals 2

    new-instance v0, LJ/V;

    invoke-direct {v0}, LJ/V;-><init>()V

    iget-object v1, p0, LJ/y;->d:LV2/c;

    invoke-static {v1, v0}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final d()V
    .locals 2

    new-instance v0, LJ/V;

    invoke-direct {v0}, LJ/V;-><init>()V

    iget-object v1, p0, LJ/y;->d:LV2/c;

    invoke-static {v1, v0}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method
