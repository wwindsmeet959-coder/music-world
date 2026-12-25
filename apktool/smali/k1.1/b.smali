.class public final Lk1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH2/a;


# instance fields
.field public final a:LD2/c;

.field public final b:LQ2/w;

.field public final c:Ljava/lang/Object;

.field public volatile d:Ll1/d;


# direct methods
.method public constructor <init>(LD2/c;LQ2/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/b;->a:LD2/c;

    iput-object p2, p0, Lk1/b;->b:LQ2/w;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/b;->c:Ljava/lang/Object;

    return-void
.end method
