.class public final LV1/j4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:I

.field public final B:LV1/h4;

.field public final C:Z

.field public final D:Ljava/lang/Boolean;

.field public final E:Ljava/lang/String;

.field public final F:Z

.field public final G:D

.field public final H:Ljava/util/List;

.field public final I:I

.field public final J:Z

.field public final K:Ljava/lang/String;

.field public final L:Z

.field public final M:Ljava/lang/String;

.field public final N:Z

.field public final O:Ljava/lang/String;

.field public final P:Ljava/lang/String;

.field public final Q:LV1/R0;

.field public final R:LV1/Q3;

.field public final S:LV1/W3;

.field public final T:LV1/a2;

.field public final U:Z

.field public final V:LU1/n;

.field public final a:Z

.field public final b:Lcom/ar/music/app/data/Settings;

.field public final c:Z

.field public final d:Lcom/ar/music/app/data/LibrarySnapshot;

.field public final e:Ljava/util/Map;

.field public final f:Ljava/util/List;

.field public final g:Ljava/util/List;

.field public final h:Ljava/util/List;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/util/Set;

.field public final k:Ljava/util/Map;

.field public final l:LV1/T2;

.field public final m:LV1/C1;

.field public final n:LV1/F0;

.field public final o:Z

.field public final p:Z

.field public final q:Z

.field public final r:Z

.field public final s:Z

.field public final t:Z

.field public final u:Z

.field public final v:Ljava/lang/String;

.field public final w:Z

.field public final x:LV1/i4;

.field public final y:Z

.field public final z:Z


# direct methods
.method public constructor <init>(ZLcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    move-object/from16 v7, p10

    move-object/from16 v8, p11

    move-object/from16 v9, p12

    move-object/from16 v10, p13

    move-object/from16 v11, p31

    move-object/from16 v12, p35

    move-object/from16 v13, p38

    move-object/from16 v14, p40

    move-object/from16 v15, p44

    move-object/from16 v0, p45

    const-string v0, "settings"

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "library"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "tracks"

    invoke-static {v0, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userPlaylists"

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloads"

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "profiles"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadingIds"

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadProgress"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "nav"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "libraryTab"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "currentTrackId"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queue"

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    invoke-static {v0, v13}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "radioMood"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "homeFeed"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "rec"

    move-object/from16 v15, p45

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "search"

    move-object/from16 v15, p46

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lyrics"

    move-object/from16 v15, p47

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "performance"

    move-object/from16 v15, p49

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    move/from16 v15, p1

    iput-boolean v15, v0, LV1/j4;->a:Z

    iput-object v1, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    move/from16 v1, p3

    iput-boolean v1, v0, LV1/j4;->c:Z

    iput-object v2, v0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    iput-object v3, v0, LV1/j4;->e:Ljava/util/Map;

    iput-object v4, v0, LV1/j4;->f:Ljava/util/List;

    iput-object v5, v0, LV1/j4;->g:Ljava/util/List;

    iput-object v6, v0, LV1/j4;->h:Ljava/util/List;

    move-object/from16 v1, p9

    iput-object v1, v0, LV1/j4;->i:Ljava/lang/String;

    iput-object v7, v0, LV1/j4;->j:Ljava/util/Set;

    iput-object v8, v0, LV1/j4;->k:Ljava/util/Map;

    iput-object v9, v0, LV1/j4;->l:LV1/T2;

    iput-object v10, v0, LV1/j4;->m:LV1/C1;

    move-object/from16 v1, p14

    iput-object v1, v0, LV1/j4;->n:LV1/F0;

    move/from16 v1, p15

    iput-boolean v1, v0, LV1/j4;->o:Z

    move/from16 v1, p16

    iput-boolean v1, v0, LV1/j4;->p:Z

    move/from16 v1, p17

    iput-boolean v1, v0, LV1/j4;->q:Z

    move/from16 v1, p18

    iput-boolean v1, v0, LV1/j4;->r:Z

    move/from16 v1, p19

    iput-boolean v1, v0, LV1/j4;->s:Z

    move/from16 v1, p20

    iput-boolean v1, v0, LV1/j4;->t:Z

    move/from16 v1, p21

    iput-boolean v1, v0, LV1/j4;->u:Z

    move-object/from16 v1, p22

    iput-object v1, v0, LV1/j4;->v:Ljava/lang/String;

    move/from16 v1, p23

    iput-boolean v1, v0, LV1/j4;->w:Z

    move-object/from16 v1, p24

    iput-object v1, v0, LV1/j4;->x:LV1/i4;

    move/from16 v1, p25

    iput-boolean v1, v0, LV1/j4;->y:Z

    move/from16 v1, p26

    iput-boolean v1, v0, LV1/j4;->z:Z

    move/from16 v1, p27

    iput v1, v0, LV1/j4;->A:I

    move-object/from16 v1, p28

    iput-object v1, v0, LV1/j4;->B:LV1/h4;

    move/from16 v1, p29

    iput-boolean v1, v0, LV1/j4;->C:Z

    move-object/from16 v1, p30

    iput-object v1, v0, LV1/j4;->D:Ljava/lang/Boolean;

    iput-object v11, v0, LV1/j4;->E:Ljava/lang/String;

    move/from16 v1, p32

    iput-boolean v1, v0, LV1/j4;->F:Z

    move-wide/from16 v1, p33

    iput-wide v1, v0, LV1/j4;->G:D

    iput-object v12, v0, LV1/j4;->H:Ljava/util/List;

    move/from16 v1, p36

    iput v1, v0, LV1/j4;->I:I

    move/from16 v1, p37

    iput-boolean v1, v0, LV1/j4;->J:Z

    iput-object v13, v0, LV1/j4;->K:Ljava/lang/String;

    move/from16 v1, p39

    iput-boolean v1, v0, LV1/j4;->L:Z

    iput-object v14, v0, LV1/j4;->M:Ljava/lang/String;

    move/from16 v1, p41

    iput-boolean v1, v0, LV1/j4;->N:Z

    move-object/from16 v1, p42

    iput-object v1, v0, LV1/j4;->O:Ljava/lang/String;

    move-object/from16 v1, p43

    iput-object v1, v0, LV1/j4;->P:Ljava/lang/String;

    move-object/from16 v1, p44

    iput-object v1, v0, LV1/j4;->Q:LV1/R0;

    move-object/from16 v1, p45

    iput-object v1, v0, LV1/j4;->R:LV1/Q3;

    move-object/from16 v1, p46

    move-object/from16 v2, p47

    iput-object v1, v0, LV1/j4;->S:LV1/W3;

    iput-object v2, v0, LV1/j4;->T:LV1/a2;

    move/from16 v1, p48

    iput-boolean v1, v0, LV1/j4;->U:Z

    move-object/from16 v1, p49

    iput-object v1, v0, LV1/j4;->V:LU1/n;

    return-void
.end method

.method public static a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;
    .locals 50

    move-object/from16 v0, p0

    move/from16 v1, p49

    move/from16 v2, p50

    and-int/lit8 v3, v1, 0x1

    if-eqz v3, :cond_0

    iget-boolean v3, v0, LV1/j4;->a:Z

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    iget-object v4, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    goto :goto_1

    :cond_1
    move-object/from16 v4, p1

    :goto_1
    and-int/lit8 v5, v1, 0x4

    if-eqz v5, :cond_2

    iget-boolean v5, v0, LV1/j4;->c:Z

    goto :goto_2

    :cond_2
    move/from16 v5, p2

    :goto_2
    and-int/lit8 v6, v1, 0x8

    if-eqz v6, :cond_3

    iget-object v6, v0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    goto :goto_3

    :cond_3
    move-object/from16 v6, p3

    :goto_3
    and-int/lit8 v7, v1, 0x10

    if-eqz v7, :cond_4

    iget-object v7, v0, LV1/j4;->e:Ljava/util/Map;

    goto :goto_4

    :cond_4
    move-object/from16 v7, p4

    :goto_4
    and-int/lit8 v8, v1, 0x20

    if-eqz v8, :cond_5

    iget-object v8, v0, LV1/j4;->f:Ljava/util/List;

    goto :goto_5

    :cond_5
    move-object/from16 v8, p5

    :goto_5
    and-int/lit8 v9, v1, 0x40

    if-eqz v9, :cond_6

    iget-object v9, v0, LV1/j4;->g:Ljava/util/List;

    goto :goto_6

    :cond_6
    move-object/from16 v9, p6

    :goto_6
    and-int/lit16 v10, v1, 0x80

    if-eqz v10, :cond_7

    iget-object v10, v0, LV1/j4;->h:Ljava/util/List;

    goto :goto_7

    :cond_7
    move-object/from16 v10, p7

    :goto_7
    and-int/lit16 v11, v1, 0x100

    if-eqz v11, :cond_8

    iget-object v11, v0, LV1/j4;->i:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v11, p8

    :goto_8
    and-int/lit16 v12, v1, 0x200

    if-eqz v12, :cond_9

    iget-object v12, v0, LV1/j4;->j:Ljava/util/Set;

    goto :goto_9

    :cond_9
    move-object/from16 v12, p9

    :goto_9
    and-int/lit16 v13, v1, 0x400

    if-eqz v13, :cond_a

    iget-object v13, v0, LV1/j4;->k:Ljava/util/Map;

    goto :goto_a

    :cond_a
    move-object/from16 v13, p10

    :goto_a
    and-int/lit16 v14, v1, 0x800

    if-eqz v14, :cond_b

    iget-object v14, v0, LV1/j4;->l:LV1/T2;

    goto :goto_b

    :cond_b
    move-object/from16 v14, p11

    :goto_b
    and-int/lit16 v15, v1, 0x1000

    if-eqz v15, :cond_c

    iget-object v15, v0, LV1/j4;->m:LV1/C1;

    goto :goto_c

    :cond_c
    move-object/from16 v15, p12

    :goto_c
    move-object/from16 v16, v11

    and-int/lit16 v11, v1, 0x2000

    if-eqz v11, :cond_d

    iget-object v11, v0, LV1/j4;->n:LV1/F0;

    goto :goto_d

    :cond_d
    move-object/from16 v11, p13

    :goto_d
    move-object/from16 v17, v11

    and-int/lit16 v11, v1, 0x4000

    if-eqz v11, :cond_e

    iget-boolean v11, v0, LV1/j4;->o:Z

    goto :goto_e

    :cond_e
    move/from16 v11, p14

    :goto_e
    const v18, 0x8000

    and-int v19, v1, v18

    if-eqz v19, :cond_f

    move/from16 v19, v11

    iget-boolean v11, v0, LV1/j4;->p:Z

    goto :goto_f

    :cond_f
    move/from16 v19, v11

    move/from16 v11, p15

    :goto_f
    const/high16 v20, 0x10000

    and-int v20, v1, v20

    if-eqz v20, :cond_10

    move/from16 v20, v11

    iget-boolean v11, v0, LV1/j4;->q:Z

    goto :goto_10

    :cond_10
    move/from16 v20, v11

    move/from16 v11, p16

    :goto_10
    const/high16 v21, 0x20000

    and-int v21, v1, v21

    if-eqz v21, :cond_11

    move/from16 v21, v11

    iget-boolean v11, v0, LV1/j4;->r:Z

    goto :goto_11

    :cond_11
    move/from16 v21, v11

    move/from16 v11, p17

    :goto_11
    const/high16 v22, 0x40000

    and-int v22, v1, v22

    if-eqz v22, :cond_12

    move/from16 v22, v11

    iget-boolean v11, v0, LV1/j4;->s:Z

    goto :goto_12

    :cond_12
    move/from16 v22, v11

    move/from16 v11, p18

    :goto_12
    const/high16 v23, 0x80000

    and-int v23, v1, v23

    if-eqz v23, :cond_13

    move/from16 v23, v11

    iget-boolean v11, v0, LV1/j4;->t:Z

    goto :goto_13

    :cond_13
    move/from16 v23, v11

    move/from16 v11, p19

    :goto_13
    const/high16 v24, 0x100000

    and-int v24, v1, v24

    if-eqz v24, :cond_14

    move/from16 v24, v11

    iget-boolean v11, v0, LV1/j4;->u:Z

    goto :goto_14

    :cond_14
    move/from16 v24, v11

    move/from16 v11, p20

    :goto_14
    const/high16 v25, 0x200000

    and-int v25, v1, v25

    if-eqz v25, :cond_15

    move/from16 v25, v11

    iget-object v11, v0, LV1/j4;->v:Ljava/lang/String;

    goto :goto_15

    :cond_15
    move/from16 v25, v11

    move-object/from16 v11, p21

    :goto_15
    const/high16 v26, 0x400000

    and-int v26, v1, v26

    if-eqz v26, :cond_16

    move-object/from16 v26, v11

    iget-boolean v11, v0, LV1/j4;->w:Z

    goto :goto_16

    :cond_16
    move-object/from16 v26, v11

    move/from16 v11, p22

    :goto_16
    const/high16 v27, 0x800000

    and-int v27, v1, v27

    if-eqz v27, :cond_17

    move/from16 v27, v11

    iget-object v11, v0, LV1/j4;->x:LV1/i4;

    goto :goto_17

    :cond_17
    move/from16 v27, v11

    move-object/from16 v11, p23

    :goto_17
    const/high16 v28, 0x1000000

    and-int v28, v1, v28

    if-eqz v28, :cond_18

    move-object/from16 v28, v11

    iget-boolean v11, v0, LV1/j4;->y:Z

    goto :goto_18

    :cond_18
    move-object/from16 v28, v11

    move/from16 v11, p24

    :goto_18
    const/high16 v29, 0x2000000

    and-int v29, v1, v29

    if-eqz v29, :cond_19

    move/from16 v29, v11

    iget-boolean v11, v0, LV1/j4;->z:Z

    goto :goto_19

    :cond_19
    move/from16 v29, v11

    move/from16 v11, p25

    :goto_19
    const/high16 v30, 0x4000000

    and-int v30, v1, v30

    if-eqz v30, :cond_1a

    move/from16 v30, v11

    iget v11, v0, LV1/j4;->A:I

    goto :goto_1a

    :cond_1a
    move/from16 v30, v11

    move/from16 v11, p26

    :goto_1a
    const/high16 v31, 0x8000000

    and-int v31, v1, v31

    if-eqz v31, :cond_1b

    move/from16 v31, v11

    iget-object v11, v0, LV1/j4;->B:LV1/h4;

    goto :goto_1b

    :cond_1b
    move/from16 v31, v11

    move-object/from16 v11, p27

    :goto_1b
    const/high16 v32, 0x10000000

    and-int v32, v1, v32

    if-eqz v32, :cond_1c

    move-object/from16 v32, v11

    iget-boolean v11, v0, LV1/j4;->C:Z

    goto :goto_1c

    :cond_1c
    move-object/from16 v32, v11

    move/from16 v11, p28

    :goto_1c
    const/high16 v33, 0x20000000

    and-int v33, v1, v33

    if-eqz v33, :cond_1d

    move/from16 v33, v11

    iget-object v11, v0, LV1/j4;->D:Ljava/lang/Boolean;

    goto :goto_1d

    :cond_1d
    move/from16 v33, v11

    move-object/from16 v11, p29

    :goto_1d
    const/high16 v34, 0x40000000    # 2.0f

    and-int v34, v1, v34

    if-eqz v34, :cond_1e

    move-object/from16 v34, v11

    iget-object v11, v0, LV1/j4;->E:Ljava/lang/String;

    goto :goto_1e

    :cond_1e
    move-object/from16 v34, v11

    move-object/from16 v11, p30

    :goto_1e
    const/high16 v35, -0x80000000

    and-int v1, v1, v35

    if-eqz v1, :cond_1f

    iget-boolean v1, v0, LV1/j4;->F:Z

    goto :goto_1f

    :cond_1f
    move/from16 v1, p31

    :goto_1f
    and-int/lit8 v35, v2, 0x1

    if-eqz v35, :cond_20

    move-object/from16 v35, v14

    move-object/from16 v36, v15

    iget-wide v14, v0, LV1/j4;->G:D

    goto :goto_20

    :cond_20
    move-object/from16 v35, v14

    move-object/from16 v36, v15

    move-wide/from16 v14, p32

    :goto_20
    and-int/lit8 v37, v2, 0x2

    if-eqz v37, :cond_21

    move-wide/from16 v37, v14

    iget-object v14, v0, LV1/j4;->H:Ljava/util/List;

    goto :goto_21

    :cond_21
    move-wide/from16 v37, v14

    move-object/from16 v14, p34

    :goto_21
    and-int/lit8 v15, v2, 0x4

    if-eqz v15, :cond_22

    iget v15, v0, LV1/j4;->I:I

    goto :goto_22

    :cond_22
    move/from16 v15, p35

    :goto_22
    and-int/lit8 v39, v2, 0x8

    move/from16 p49, v15

    if-eqz v39, :cond_23

    iget-boolean v15, v0, LV1/j4;->J:Z

    goto :goto_23

    :cond_23
    move/from16 v15, p36

    :goto_23
    and-int/lit8 v39, v2, 0x10

    if-eqz v39, :cond_24

    move/from16 v39, v15

    iget-object v15, v0, LV1/j4;->K:Ljava/lang/String;

    goto :goto_24

    :cond_24
    move/from16 v39, v15

    move-object/from16 v15, p37

    :goto_24
    and-int/lit8 v40, v2, 0x20

    if-eqz v40, :cond_25

    move/from16 v40, v1

    iget-boolean v1, v0, LV1/j4;->L:Z

    goto :goto_25

    :cond_25
    move/from16 v40, v1

    move/from16 v1, p38

    :goto_25
    and-int/lit8 v41, v2, 0x40

    if-eqz v41, :cond_26

    move/from16 v41, v1

    iget-object v1, v0, LV1/j4;->M:Ljava/lang/String;

    goto :goto_26

    :cond_26
    move/from16 v41, v1

    move-object/from16 v1, p39

    :goto_26
    move/from16 v42, v5

    and-int/lit16 v5, v2, 0x80

    if-eqz v5, :cond_27

    iget-boolean v5, v0, LV1/j4;->N:Z

    goto :goto_27

    :cond_27
    move/from16 v5, p40

    :goto_27
    move/from16 v43, v5

    and-int/lit16 v5, v2, 0x100

    if-eqz v5, :cond_28

    iget-object v5, v0, LV1/j4;->O:Ljava/lang/String;

    goto :goto_28

    :cond_28
    move-object/from16 v5, p41

    :goto_28
    move-object/from16 v44, v5

    and-int/lit16 v5, v2, 0x200

    if-eqz v5, :cond_29

    iget-object v5, v0, LV1/j4;->P:Ljava/lang/String;

    goto :goto_29

    :cond_29
    move-object/from16 v5, p42

    :goto_29
    move-object/from16 v45, v5

    and-int/lit16 v5, v2, 0x400

    if-eqz v5, :cond_2a

    iget-object v5, v0, LV1/j4;->Q:LV1/R0;

    goto :goto_2a

    :cond_2a
    move-object/from16 v5, p43

    :goto_2a
    move/from16 v46, v3

    and-int/lit16 v3, v2, 0x800

    if-eqz v3, :cond_2b

    iget-object v3, v0, LV1/j4;->R:LV1/Q3;

    goto :goto_2b

    :cond_2b
    move-object/from16 v3, p44

    :goto_2b
    move-object/from16 v47, v3

    and-int/lit16 v3, v2, 0x1000

    if-eqz v3, :cond_2c

    iget-object v3, v0, LV1/j4;->S:LV1/W3;

    goto :goto_2c

    :cond_2c
    move-object/from16 v3, p45

    :goto_2c
    move-object/from16 v48, v3

    and-int/lit16 v3, v2, 0x2000

    if-eqz v3, :cond_2d

    iget-object v3, v0, LV1/j4;->T:LV1/a2;

    goto :goto_2d

    :cond_2d
    move-object/from16 v3, p46

    :goto_2d
    move-object/from16 v49, v3

    and-int/lit16 v3, v2, 0x4000

    if-eqz v3, :cond_2e

    iget-boolean v3, v0, LV1/j4;->U:Z

    goto :goto_2e

    :cond_2e
    move/from16 v3, p47

    :goto_2e
    and-int v2, v2, v18

    if-eqz v2, :cond_2f

    iget-object v2, v0, LV1/j4;->V:LU1/n;

    goto :goto_2f

    :cond_2f
    move-object/from16 v2, p48

    :goto_2f
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "settings"

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "library"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "tracks"

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userPlaylists"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloads"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "profiles"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadingIds"

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadProgress"

    invoke-static {v0, v13}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "nav"

    move/from16 v18, v3

    move-object/from16 v3, v35

    invoke-static {v0, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "libraryTab"

    move-object/from16 v3, v36

    invoke-static {v0, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "currentTrackId"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queue"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "radioMood"

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "homeFeed"

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "rec"

    move-object/from16 v36, v5

    move-object/from16 v5, v47

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "search"

    move-object/from16 v5, v48

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lyrics"

    move-object/from16 v5, v49

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "performance"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LV1/j4;

    move-object/from16 p0, v0

    move/from16 p1, v46

    move-object/from16 p2, v4

    move/from16 p3, v42

    move-object/from16 p4, v6

    move-object/from16 p5, v7

    move-object/from16 p6, v8

    move-object/from16 p7, v9

    move-object/from16 p8, v10

    move-object/from16 p9, v16

    move-object/from16 p10, v12

    move-object/from16 p11, v13

    move-object/from16 p12, v35

    move-object/from16 p13, v3

    move-object/from16 p14, v17

    move/from16 p15, v19

    move/from16 p16, v20

    move/from16 p17, v21

    move/from16 p18, v22

    move/from16 p19, v23

    move/from16 p20, v24

    move/from16 p21, v25

    move-object/from16 p22, v26

    move/from16 p23, v27

    move-object/from16 p24, v28

    move/from16 p25, v29

    move/from16 p26, v30

    move/from16 p27, v31

    move-object/from16 p28, v32

    move/from16 p29, v33

    move-object/from16 p30, v34

    move-object/from16 p31, v11

    move/from16 p32, v40

    move-wide/from16 p33, v37

    move-object/from16 p35, v14

    move/from16 p36, p49

    move/from16 p37, v39

    move-object/from16 p38, v15

    move/from16 p39, v41

    move-object/from16 p40, v1

    move/from16 p41, v43

    move-object/from16 p42, v44

    move-object/from16 p43, v45

    move-object/from16 p44, v36

    move-object/from16 p45, v47

    move-object/from16 p46, v48

    move-object/from16 p47, v5

    move/from16 p48, v18

    move-object/from16 p49, v2

    invoke-direct/range {p0 .. p49}, LV1/j4;-><init>(ZLcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;)V

    return-object v0
.end method


# virtual methods
.method public final b()LV1/R0;
    .locals 1

    iget-object v0, p0, LV1/j4;->Q:LV1/R0;

    return-object v0
.end method

.method public final c()Lcom/ar/music/app/data/LibrarySnapshot;
    .locals 1

    iget-object v0, p0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LV1/j4;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final e()LV1/Q3;
    .locals 1

    iget-object v0, p0, LV1/j4;->R:LV1/Q3;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LV1/j4;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LV1/j4;

    iget-boolean v1, p1, LV1/j4;->a:Z

    iget-boolean v3, p0, LV1/j4;->a:Z

    if-eq v3, v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    iget-object v3, p1, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, LV1/j4;->c:Z

    iget-boolean v3, p1, LV1/j4;->c:Z

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    iget-object v3, p1, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, LV1/j4;->e:Ljava/util/Map;

    iget-object v3, p1, LV1/j4;->e:Ljava/util/Map;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, LV1/j4;->f:Ljava/util/List;

    iget-object v3, p1, LV1/j4;->f:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, LV1/j4;->g:Ljava/util/List;

    iget-object v3, p1, LV1/j4;->g:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, LV1/j4;->h:Ljava/util/List;

    iget-object v3, p1, LV1/j4;->h:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, LV1/j4;->i:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->i:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, LV1/j4;->j:Ljava/util/Set;

    iget-object v3, p1, LV1/j4;->j:Ljava/util/Set;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, LV1/j4;->k:Ljava/util/Map;

    iget-object v3, p1, LV1/j4;->k:Ljava/util/Map;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, LV1/j4;->l:LV1/T2;

    iget-object v3, p1, LV1/j4;->l:LV1/T2;

    if-eq v1, v3, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, LV1/j4;->m:LV1/C1;

    iget-object v3, p1, LV1/j4;->m:LV1/C1;

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget-object v1, p0, LV1/j4;->n:LV1/F0;

    iget-object v3, p1, LV1/j4;->n:LV1/F0;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-boolean v1, p0, LV1/j4;->o:Z

    iget-boolean v3, p1, LV1/j4;->o:Z

    if-eq v1, v3, :cond_10

    return v2

    :cond_10
    iget-boolean v1, p0, LV1/j4;->p:Z

    iget-boolean v3, p1, LV1/j4;->p:Z

    if-eq v1, v3, :cond_11

    return v2

    :cond_11
    iget-boolean v1, p0, LV1/j4;->q:Z

    iget-boolean v3, p1, LV1/j4;->q:Z

    if-eq v1, v3, :cond_12

    return v2

    :cond_12
    iget-boolean v1, p0, LV1/j4;->r:Z

    iget-boolean v3, p1, LV1/j4;->r:Z

    if-eq v1, v3, :cond_13

    return v2

    :cond_13
    iget-boolean v1, p0, LV1/j4;->s:Z

    iget-boolean v3, p1, LV1/j4;->s:Z

    if-eq v1, v3, :cond_14

    return v2

    :cond_14
    iget-boolean v1, p0, LV1/j4;->t:Z

    iget-boolean v3, p1, LV1/j4;->t:Z

    if-eq v1, v3, :cond_15

    return v2

    :cond_15
    iget-boolean v1, p0, LV1/j4;->u:Z

    iget-boolean v3, p1, LV1/j4;->u:Z

    if-eq v1, v3, :cond_16

    return v2

    :cond_16
    iget-object v1, p0, LV1/j4;->v:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->v:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    return v2

    :cond_17
    iget-boolean v1, p0, LV1/j4;->w:Z

    iget-boolean v3, p1, LV1/j4;->w:Z

    if-eq v1, v3, :cond_18

    return v2

    :cond_18
    iget-object v1, p0, LV1/j4;->x:LV1/i4;

    iget-object v3, p1, LV1/j4;->x:LV1/i4;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    return v2

    :cond_19
    iget-boolean v1, p0, LV1/j4;->y:Z

    iget-boolean v3, p1, LV1/j4;->y:Z

    if-eq v1, v3, :cond_1a

    return v2

    :cond_1a
    iget-boolean v1, p0, LV1/j4;->z:Z

    iget-boolean v3, p1, LV1/j4;->z:Z

    if-eq v1, v3, :cond_1b

    return v2

    :cond_1b
    iget v1, p0, LV1/j4;->A:I

    iget v3, p1, LV1/j4;->A:I

    if-eq v1, v3, :cond_1c

    return v2

    :cond_1c
    iget-object v1, p0, LV1/j4;->B:LV1/h4;

    iget-object v3, p1, LV1/j4;->B:LV1/h4;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    return v2

    :cond_1d
    iget-boolean v1, p0, LV1/j4;->C:Z

    iget-boolean v3, p1, LV1/j4;->C:Z

    if-eq v1, v3, :cond_1e

    return v2

    :cond_1e
    iget-object v1, p0, LV1/j4;->D:Ljava/lang/Boolean;

    iget-object v3, p1, LV1/j4;->D:Ljava/lang/Boolean;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    return v2

    :cond_1f
    iget-object v1, p0, LV1/j4;->E:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    return v2

    :cond_20
    iget-boolean v1, p0, LV1/j4;->F:Z

    iget-boolean v3, p1, LV1/j4;->F:Z

    if-eq v1, v3, :cond_21

    return v2

    :cond_21
    iget-wide v3, p0, LV1/j4;->G:D

    iget-wide v5, p1, LV1/j4;->G:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_22

    return v2

    :cond_22
    iget-object v1, p0, LV1/j4;->H:Ljava/util/List;

    iget-object v3, p1, LV1/j4;->H:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    return v2

    :cond_23
    iget v1, p0, LV1/j4;->I:I

    iget v3, p1, LV1/j4;->I:I

    if-eq v1, v3, :cond_24

    return v2

    :cond_24
    iget-boolean v1, p0, LV1/j4;->J:Z

    iget-boolean v3, p1, LV1/j4;->J:Z

    if-eq v1, v3, :cond_25

    return v2

    :cond_25
    iget-object v1, p0, LV1/j4;->K:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->K:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    return v2

    :cond_26
    iget-boolean v1, p0, LV1/j4;->L:Z

    iget-boolean v3, p1, LV1/j4;->L:Z

    if-eq v1, v3, :cond_27

    return v2

    :cond_27
    iget-object v1, p0, LV1/j4;->M:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->M:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    return v2

    :cond_28
    iget-boolean v1, p0, LV1/j4;->N:Z

    iget-boolean v3, p1, LV1/j4;->N:Z

    if-eq v1, v3, :cond_29

    return v2

    :cond_29
    iget-object v1, p0, LV1/j4;->O:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->O:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2a

    return v2

    :cond_2a
    iget-object v1, p0, LV1/j4;->P:Ljava/lang/String;

    iget-object v3, p1, LV1/j4;->P:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2b

    return v2

    :cond_2b
    iget-object v1, p0, LV1/j4;->Q:LV1/R0;

    iget-object v3, p1, LV1/j4;->Q:LV1/R0;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    return v2

    :cond_2c
    iget-object v1, p0, LV1/j4;->R:LV1/Q3;

    iget-object v3, p1, LV1/j4;->R:LV1/Q3;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    return v2

    :cond_2d
    iget-object v1, p0, LV1/j4;->S:LV1/W3;

    iget-object v3, p1, LV1/j4;->S:LV1/W3;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    return v2

    :cond_2e
    iget-object v1, p0, LV1/j4;->T:LV1/a2;

    iget-object v3, p1, LV1/j4;->T:LV1/a2;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2f

    return v2

    :cond_2f
    iget-boolean v1, p0, LV1/j4;->U:Z

    iget-boolean v3, p1, LV1/j4;->U:Z

    if-eq v1, v3, :cond_30

    return v2

    :cond_30
    iget-object v1, p0, LV1/j4;->V:LU1/n;

    iget-object p1, p1, LV1/j4;->V:LU1/n;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_31

    return v2

    :cond_31
    return v0
.end method

.method public final f()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LV1/j4;->e:Ljava/util/Map;

    return-object v0
.end method

.method public final hashCode()I
    .locals 5

    iget-boolean v0, p0, LV1/j4;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, LV1/j4;->c:Z

    invoke-static {v2, v1, v0}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LV1/j4;->f:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, LV1/j4;->g:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, LV1/j4;->h:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, LV1/j4;->i:Ljava/lang/String;

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LV1/j4;->j:Ljava/util/Set;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v0

    mul-int/2addr v3, v1

    iget-object v0, p0, LV1/j4;->k:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LV1/j4;->l:LV1/T2;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v0

    mul-int/2addr v3, v1

    iget-object v0, p0, LV1/j4;->m:LV1/C1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LV1/j4;->n:LV1/F0;

    if-nez v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, LV1/F0;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, LV1/j4;->o:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->p:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->q:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->r:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->s:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->t:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->u:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->v:Ljava/lang/String;

    if-nez v3, :cond_2

    move v3, v2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_2
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, LV1/j4;->w:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->x:LV1/i4;

    if-nez v3, :cond_3

    move v3, v2

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, LV1/i4;->hashCode()I

    move-result v3

    :goto_3
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, LV1/j4;->y:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->z:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget v3, p0, LV1/j4;->A:I

    invoke-static {v3, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v3, p0, LV1/j4;->B:LV1/h4;

    if-nez v3, :cond_4

    move v3, v2

    goto :goto_4

    :cond_4
    invoke-virtual {v3}, LV1/h4;->hashCode()I

    move-result v3

    :goto_4
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, LV1/j4;->C:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->D:Ljava/lang/Boolean;

    if-nez v3, :cond_5

    move v3, v2

    goto :goto_5

    :cond_5
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_5
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v0, v1, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->F:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-wide v3, p0, LV1/j4;->G:D

    invoke-static {v3, v4}, Ljava/lang/Double;->hashCode(D)I

    move-result v3

    add-int/2addr v3, v0

    mul-int/2addr v3, v1

    iget-object v0, p0, LV1/j4;->H:Ljava/util/List;

    invoke-static {v0, v3, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget v3, p0, LV1/j4;->I:I

    invoke-static {v3, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->J:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->K:Ljava/lang/String;

    invoke-static {v0, v1, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->L:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->M:Ljava/lang/String;

    invoke-static {v0, v1, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v3, p0, LV1/j4;->N:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v3, p0, LV1/j4;->O:Ljava/lang/String;

    if-nez v3, :cond_6

    move v3, v2

    goto :goto_6

    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_6
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LV1/j4;->P:Ljava/lang/String;

    if-nez v3, :cond_7

    goto :goto_7

    :cond_7
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_7
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LV1/j4;->Q:LV1/R0;

    invoke-virtual {v2}, LV1/R0;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LV1/j4;->R:LV1/Q3;

    invoke-virtual {v0}, LV1/Q3;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LV1/j4;->S:LV1/W3;

    invoke-virtual {v2}, LV1/W3;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LV1/j4;->T:LV1/a2;

    invoke-virtual {v0}, LV1/a2;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LV1/j4;->U:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v1, p0, LV1/j4;->V:LU1/n;

    invoke-virtual {v1}, LU1/n;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "UiState(booting="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LV1/j4;->a:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", settings="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", settingsLoaded="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->c:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", library="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", tracks="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", userPlaylists="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloads="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->g:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", profiles="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->h:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", activeProfileId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadingIds="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->j:Ljava/util/Set;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadProgress="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->k:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", nav="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->l:LV1/T2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", libraryTab="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->m:LV1/C1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", detail="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->n:LV1/F0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", playerOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->o:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", queueOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->p:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", lyricsOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->q:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", settingsOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->r:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", aboutOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->s:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", guideOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->t:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", profileEditorOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->u:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", profileEditorId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", playlistModalOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->w:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", trackMenu="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->x:LV1/i4;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", launchVisible="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->y:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", launchPreview="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->z:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", launchNonce="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LV1/j4;->A:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", toast="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->B:LV1/h4;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", playerReady="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->C:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", backendOnline="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->D:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", currentTrackId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", isPlaying="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->F:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", durationSec="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LV1/j4;->G:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", queue="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->H:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", queueIndex="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LV1/j4;->I:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", shuffle="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->J:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", repeat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->K:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", radioActive="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->L:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", radioMood="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->M:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", radioLoading="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->N:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", radioError="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->O:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", playbackError="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->P:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", homeFeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->Q:LV1/R0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", rec="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->R:LV1/Q3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", search="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->S:LV1/W3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", lyrics="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->T:LV1/a2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", visualizerGranted="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LV1/j4;->U:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", performance="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV1/j4;->V:LU1/n;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
