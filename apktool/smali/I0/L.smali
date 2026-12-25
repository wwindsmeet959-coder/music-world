.class public final LI0/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI0/M;


# instance fields
.field public final d:Ljava/lang/Object;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/L;->d:Ljava/lang/Object;

    iput-boolean p2, p0, LI0/L;->e:Z

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget-boolean v0, p0, LI0/L;->e:Z

    return v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LI0/L;->d:Ljava/lang/Object;

    return-object v0
.end method
