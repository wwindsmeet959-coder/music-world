.class public final LJ/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/a1;


# instance fields
.field public final a:Lq2/n;


# direct methods
.method public constructor <init>(LD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, LJ/U;->a:Lq2/n;

    return-void
.end method


# virtual methods
.method public final a(LJ/n0;)Ljava/lang/Object;
    .locals 0

    iget-object p1, p0, LJ/U;->a:Lq2/n;

    invoke-virtual {p1}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
