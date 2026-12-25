.class public final Lk2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/V;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/c$c;
    }
.end annotation


# static fields
.field public static final d:Lr1/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr1/b;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Landroidx/lifecycle/V;

.field private final c:Landroidx/lifecycle/V;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lk2/c$a;

    invoke-direct {v0}, Lk2/c$a;-><init>()V

    sput-object v0, Lk2/c;->d:Lr1/b;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Landroidx/lifecycle/V;Lj2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/lifecycle/V;",
            "Lj2/d;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/c;->a:Ljava/util/Map;

    iput-object p2, p0, Lk2/c;->b:Landroidx/lifecycle/V;

    new-instance p1, Lk2/c$b;

    invoke-direct {p1, p0, p3}, Lk2/c$b;-><init>(Lk2/c;Lj2/d;)V

    iput-object p1, p0, Lk2/c;->c:Landroidx/lifecycle/V;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Landroidx/lifecycle/T;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/T;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    iget-object v0, p0, Lk2/c;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lk2/c;->c:Landroidx/lifecycle/V;

    invoke-interface {v0, p1}, Landroidx/lifecycle/V;->a(Ljava/lang/Class;)Landroidx/lifecycle/T;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lk2/c;->b:Landroidx/lifecycle/V;

    invoke-interface {v0, p1}, Landroidx/lifecycle/V;->a(Ljava/lang/Class;)Landroidx/lifecycle/T;

    move-result-object p1

    return-object p1
.end method

.method public c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/T;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lr1/c;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lk2/c;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lk2/c;->c:Landroidx/lifecycle/V;

    invoke-interface {v0, p1, p2}, Landroidx/lifecycle/V;->c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lk2/c;->b:Landroidx/lifecycle/V;

    invoke-interface {v0, p1, p2}, Landroidx/lifecycle/V;->c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;

    move-result-object p1

    return-object p1
.end method
