.class public final Lu0/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/g0;


# instance fields
.field public final d:Lu0/b0;


# direct methods
.method public constructor <init>(Lu0/b0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu0/c0;->d:Lu0/b0;

    return-void
.end method


# virtual methods
.method public final F()Z
    .locals 1

    iget-object v0, p0, Lu0/c0;->d:Lu0/b0;

    check-cast v0, LV/p;

    iget-object v0, v0, LV/p;->d:LV/p;

    iget-boolean v0, v0, LV/p;->p:Z

    return v0
.end method
