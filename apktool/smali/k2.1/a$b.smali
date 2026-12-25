.class public final Lk2/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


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

.field private final b:Lj2/d;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lj2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lj2/d;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/a$b;->a:Ljava/util/Map;

    iput-object p2, p0, Lk2/a$b;->b:Lj2/d;

    return-void
.end method

.method private b(Landroidx/lifecycle/V;)Landroidx/lifecycle/V;
    .locals 3

    new-instance v0, Lk2/c;

    iget-object v1, p0, Lk2/a$b;->a:Ljava/util/Map;

    invoke-static {p1}, Ln2/c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/V;

    iget-object v2, p0, Lk2/a$b;->b:Lj2/d;

    invoke-direct {v0, v1, p1, v2}, Lk2/c;-><init>(Ljava/util/Map;Landroidx/lifecycle/V;Lj2/d;)V

    return-object v0
.end method


# virtual methods
.method public a(Lc/l;Landroidx/lifecycle/V;)Landroidx/lifecycle/V;
    .locals 0

    invoke-direct {p0, p2}, Lk2/a$b;->b(Landroidx/lifecycle/V;)Landroidx/lifecycle/V;

    move-result-object p1

    return-object p1
.end method
